#!/usr/bin/env bash

# Compiles the Blitz3D files the Blitz3D converter generated with blitzcc -c (compile only: no executable is written and
# nothing runs; a Blitz3D program would open a graphics window). The Blitz3D files are the Goose converter's output
# translated to Blitz3D, so a project is one program like Goose: the hand written runtime, the Blitz3D sources of the
# dependencies (META-INF/blitz3d/src of their jars) and this project are copied to one tree and Blitz3DProgramGenerator
# writes jprogram.bb (class ids, globals, the runtime, every file, method dispatchers, field accessors, String literals,
# the main program, and stubs for classes of dependencies Maven does not add, which are reported).
# This project's sources are written to <output>/src.
# Arguments: source_dir output_dir object_dir dependency_dir runtime_dir compiler "flags" artifactId fail_on_error

set -uo pipefail

export PATH="/usr/local/bin:/usr/bin:/bin:$PATH"
export LC_ALL=C

source_dir="$(cygpath -u "$1")"
output_dir="$(cygpath -u "$2")"
object_dir="$(cygpath -u "$3")"
dependency_dir="$(cygpath -u "$4")"
runtime_dir="$(cygpath -u "$5")"
compiler="$(cygpath -u "$6")"
read -r -a compiler_flags <<< "$7"
artifact="$8"
fail_on_error="${9:-true}"
generator="G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/src/main/java/org/allbinary/converter/blitz3d/Blitz3DProgramGenerator.java"
# blitzcc finds its runtime and command set through BLITZPATH (the folder of bin)
BLITZPATH="$(cygpath -w "$(dirname "$(dirname "$compiler")")")"
export BLITZPATH

if [ ! -d "$source_dir" ]; then
    echo "No Blitz3D sources: $source_dir"
    exit 0
fi

rm -rf "$output_dir" "$object_dir"
tree="$object_dir/tree"
mkdir -p "$output_dir/src" "$output_dir/modules/$artifact" "$tree"
cp -R "$source_dir/." "$output_dir/src/"
# The sources again under modules/<artifactId>: all dependency jars are unpacked into one folder, so a class two modules
# have (a platform variant and its No*/Null*/None* stub) is only told apart there
cp -R "$source_dir/." "$output_dir/modules/$artifact/"
cp -R "$runtime_dir/." "$tree/"
if [ -d "$dependency_dir/src" ]; then
    cp -R "$dependency_dir/src/." "$tree/"
fi
# A file more dependency modules have: the one of a module that is not a No*/Null*/None* stub, else the one with more
# functions (a superset satisfies code written against the smaller one), as for Goose
if [ -d "$dependency_dir/modules" ]; then
    perl -e '
        use strict;
        my ($modules, $target) = @ARGV;
        my %candidates;
        opendir(my $dir, $modules) or exit 0;
        my @names = sort grep { !/^\./ && -d "$modules/$_" } readdir($dir);
        closedir($dir);
        for my $module (@names) {
            my @stack = ("");
            while (@stack) {
                my $relative = shift @stack;
                my $path = $relative eq "" ? "$modules/$module" : "$modules/$module/$relative";
                if (-d $path) {
                    opendir(my $sub, $path) or next;
                    push @stack, map { $relative eq "" ? $_ : "$relative/$_" } grep { !/^\./ } readdir($sub);
                    closedir($sub);
                } elsif ($relative =~ /\.bb$/) {
                    push @{$candidates{$relative}}, $module;
                }
            }
        }
        sub stub { return $_[0] =~ /^(No|Null|None)[A-Z]/ ? 1 : 0; }
        sub members {
            my ($file) = @_;
            open(my $in, "<", $file) or return 0;
            my $count = 0;
            while (my $line = <$in>) { $count++ if $line =~ /^Function /; }
            close($in);
            return $count;
        }
        for my $relative (sort keys %candidates) {
            my @list = @{$candidates{$relative}};
            next if @list < 2;
            my $best = $list[0];
            for my $module (@list[1..$#list]) {
                my ($a, $b) = (stub($best), stub($module));
                if ($a != $b) {
                    $best = $module if $a;
                } elsif (members("$modules/$module/$relative") > members("$modules/$best/$relative")) {
                    $best = $module;
                }
            }
            print "Blitz3D duplicate file $relative: using $best (of @list)\n";
            system("cp", "$modules/$best/$relative", "$target/$relative");
        }
    ' "$dependency_dir/modules" "$tree"
fi
cp -R "$source_dir/." "$tree/"
echo "Blitz3D files: $(find "$source_dir" -type f -name '*.bb' | wc -l)"

# A deep project folder plus a deep package can pass the Windows 260 character path limit, so the program is made in a
# short temporary copy of the tree
short_tree="$(mktemp -d /tmp/b3dXXXXXX)"
trap 'rm -rf "$short_tree"' EXIT
cp -R "$tree/." "$short_tree/"
cd "$short_tree" || exit 1
generated="$(java "$generator" . jprogram.bb)" || { echo "$generated"; exit 1; }
echo "$generated"
# The classes the program has, so an optional dependency adder adds only classes no file defines
grep -h -o -E "^; j(class|interface) [A-Za-z0-9_]+" -r --include='*.bb' . | sed 's/^.* //' | sort -u > "$object_dir/defined.txt"
cp jprogram.bb "$object_dir/"

# blitzcc -c: parse, generate, translate and assemble the whole program (no executable). It stops at the first error and
# prints "file":line:column:line:column:message; any exit code other than 0 (an error, or a crash of the compiler) fails.
output="$("$compiler" "${compiler_flags[@]}" jprogram.bb 2>&1)"
status=$?
echo "$output" | grep -E '^"' | head -50
errors=0
if [ "$status" != "0" ]; then
    errors=1
fi
# A class no file of the program defines (an optional dependency of a dependency or a Java library class the runtime
# does not have), a member or virtual method no class of the program has, or a variable a function does not declare
# (Blitz3D silently makes it a new local): the module fails, so the dependency is added or the converter is fixed
stubbed="$(echo "$generated" | grep -c -E '^Blitz3D (missing class|unresolved|undeclared):')"
errors=$((errors + stubbed))
if [ "$status" = "0" ] && [ "$errors" = "0" ]; then
    echo "Blitz3D compiled: $artifact"
    exit 0
fi
echo "Blitz3D errors: $errors (blitzcc exit $status)"
echo "Blitz3D build failed: $artifact" >&2
if [ "$fail_on_error" = "true" ]; then
    exit 1
fi
exit 0
