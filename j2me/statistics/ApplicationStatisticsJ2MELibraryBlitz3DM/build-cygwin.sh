#!/usr/bin/env bash

# Own converter and runtime (2026-12): the Blitz3D files now come from the Blitz3D converter's own XSL (converter/blitz3d),
# not from the Goose output translated as said below, and the runtime class files in workblitz3d J2SEForBlitz3DLibraryBlitz3DM are
# Blitz3D source (the Goose route that first made them is retired: planned_language_build/blitz3d/retired_goose_route).
# The live runtime is hand owned as it is: it predates the Goose runtime additions of 2026-11-29, so the retired script's
# output differs in java/lang/String.bb, java/lang/Thread.bb, java/util/Calendar.bb and has java/util/TimeZone.bb,
# which live lacks (ownconv b32); those additions were ported by hand in Tier 3 (2026-12-08).
# Tier 3 (2026-12-08): Blitz3DProgramGenerator -clinits writes a main program that runs every static initializer, and
# blitzcc compiles AND runs jprogram.bb (no -c, no -o: no executable is written) started by PowerShell with a hidden window
# (a Blitz3D program opens a graphics window), capped by BLITZ3D_RUN_SECONDS (default 1800). The runtime writes the program's
# output to the file named on its command line (jrun.out, copied to <object>/run.out): a reset line for each initializer
# that leaves an exception, "Blitz3D static initializers run: N (K left an exception)" and "Blitz3D program initialized";
# without both lines (a crash, a runtime error, System.exit, a timeout) the module fails ("Blitz3D static initializer run
# failed"). A compile error stops blitzcc before "Executing..." and fails the module as before.
# Before Tier 3: compiled the Blitz3D files with blitzcc -c (compile only). The Blitz3D files were once the Goose converter's output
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
generated="$(java -Xmx2g "$generator" . jprogram.bb -clinits)" || { echo "$generated"; exit 1; }
echo "$generated"
# The classes the program has, so an optional dependency adder adds only classes no file defines
grep -h -o -E "^; j(class|interface) [A-Za-z0-9_]+" -r --include='*.bb' . | sed 's/^.* //' | sort -u > "$object_dir/defined.txt"
cp jprogram.bb "$object_dir/"

# blitzcc without -c: parse, generate, translate and assemble the whole program, then run it in memory (no executable is
# written). It stops at the first compile error and prints "file":line:column:line:column:message before "Executing...";
# a compile error or a crash of the compiler fails. The program runs every static initializer and writes its lines to
# jrun.out (its command line). PowerShell starts blitzcc with a hidden window and kills it after BLITZ3D_RUN_SECONDS.
run_flags=()
for flag in "${compiler_flags[@]}"; do
    [ "$flag" = "-c" ] || run_flags+=("$flag")
done
cat > jrun.ps1 <<'EOF'
param([string]$compiler, [string]$directory, [int]$seconds, [string]$flags)
$arguments = @()
foreach ($flag in ($flags -split ' ')) { if ($flag -ne '') { $arguments += $flag } }
$arguments += 'jprogram.bb'
$arguments += 'jrun.out'
$process = Start-Process -FilePath $compiler -ArgumentList $arguments -WorkingDirectory $directory -WindowStyle Hidden -PassThru -RedirectStandardOutput (Join-Path $directory 'jcompile.out') -RedirectStandardError (Join-Path $directory 'jcompile.err')
$handle = $process.Handle
if (-not $process.WaitForExit($seconds * 1000)) {
    Stop-Process -Id $process.Id -Force
    exit 124
}
exit $process.ExitCode
EOF
run_seconds="${BLITZ3D_RUN_SECONDS:-1800}"
"$(cygpath -u 'C:\Windows\System32\WindowsPowerShell\v1.0\powershell.exe')" -NoProfile -NonInteractive -ExecutionPolicy Bypass -File "$(cygpath -w "$short_tree/jrun.ps1")" \
    "$(cygpath -w "$compiler")" "$(cygpath -w "$short_tree")" "$run_seconds" "${run_flags[*]}" < /dev/null
status=$?
output="$(cat jcompile.out jcompile.err 2>/dev/null | tr -d '\r')"
echo "$output" | grep -E '^"' | head -50
errors=0
compiled=0
if echo "$output" | grep -q '^Executing\.\.\.'; then
    compiled=1
fi
if [ "$compiled" = "0" ]; then
    errors=1
    [ "$status" = "0" ] && status=1
else
    # The run: the reset lines, the count line and the end line (exit code of a finished run is not checked: a Blitz3D
    # runtime error also ends with 0, so only the two lines prove the run)
    tr -d '\r' < jrun.out > "$object_dir/run.out" 2>/dev/null
    grep -E '^Blitz3D static initializer .* left exception .* \(reset\)$' "$object_dir/run.out" | head -2000
    grep -E '^Blitz3D static initializers run: ' "$object_dir/run.out"
    if [ "$status" = "124" ] || ! grep -q '^Blitz3D static initializers run: ' "$object_dir/run.out" || ! grep -q '^Blitz3D program initialized$' "$object_dir/run.out"; then
        echo "Blitz3D static initializer run failed: $artifact (exit $status, $(wc -l < "$object_dir/run.out" 2>/dev/null || echo 0) output lines; last: $(tail -1 "$object_dir/run.out" 2>/dev/null))"
        errors=1
    fi
    status=0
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
