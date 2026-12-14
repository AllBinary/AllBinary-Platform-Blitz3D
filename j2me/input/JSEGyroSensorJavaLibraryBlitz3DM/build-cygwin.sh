#!/usr/bin/env bash

# Own converter and runtime (2026-12): the Blitz3D files come from the Blitz3D converter's own XSL (converter/blitz3d), and
# the runtime class files in workblitz3d J2SEForBlitz3DLibraryBlitz3DM are hand owned Blitz3D source (the Goose route that
# first made them is retired).
# Tier 3 (2026-12-08): Blitz3DProgramGenerator -clinits writes a main program that runs every static initializer, and
# blitzcc compiles AND runs jprogram.bb (no -c, no -o: no executable is written).
# Integration s1 (2026-12-14, the Teal/C3/Wave/Kit/Hare run check standard):
# - the generator's output and exit status are checked; it prints "Blitz3D static initializers to run: N" and a random
#   "Blitz3D check key: <key>" made for this generation only;
# - blitzcc is started by planned_language_build/blitz3d/blitz3d_run.ps1: no console, SW_HIDE, stdin NUL, in a job object
#   (3500 MB per process, BLITZ3D_RUN_SECONDS timeout (default 2700; s2: the SWT program alone compiles ~10 min) ends the job: exit 124); a Blitz3D runtime error opens a
#   MessageBox, which the runner sees within 50 ms and ends the job (exit 3, the dialog text in jrunerror.txt);
# - the module passes only when blitzcc compiled ("Executing..." and no compile error line), exited 0, and the last three
#   non-empty lines of the run output (CR stripped) are exactly "Blitz3D program initialized", the key line and
#   "Blitz3D static initializers run: N (K left an exception)" with N = the generator's count and K = the number of
#   "Blitz3D static initializer X__clinit left exception ... (reset)" lines (only Java throwables are report-and-continue).
#   No retries. End/System.exit inside an initializer, a crash, a runtime error, a timeout, a missing or fake count line fail.
# The project is one program: the hand written runtime, the Blitz3D sources of the dependencies (META-INF/blitz3d/src of
# their jars) and this project are copied to one tree and Blitz3DProgramGenerator writes jprogram.bb.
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
generator="${BLITZ3D_GENERATOR:-G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/src/main/java/org/allbinary/converter/blitz3d/Blitz3DProgramGenerator.java}"
runner="${BLITZ3D_RUNNER:-G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/planned_language_build/blitz3d/blitz3d_run.ps1}"
# blitzcc finds its runtime and command set through BLITZPATH (the folder of bin)
BLITZPATH="$(cygpath -w "$(dirname "$(dirname "$compiler")")")"
export BLITZPATH

if [ ! -d "$source_dir" ]; then
    echo "No Blitz3D sources: $source_dir"
    exit 0
fi

fail() {
    echo "Blitz3D run failed: $artifact: $1"
    echo "Blitz3D build failed: $artifact" >&2
    if [ "$fail_on_error" = "true" ]; then
        exit 1
    fi
    exit 0
}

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
# s2: the module's own .bb files (the generator fails a jm_ call no class has only when one of them makes it)
( cd "$source_dir" && find . -type f -name '*.bb' ) > jown.txt
java -Xmx2g "$generator" . jprogram.bb -clinits > "$object_dir/generator.out" 2>&1
generator_status=$?
tr -d '\r' < "$object_dir/generator.out"
[ "$generator_status" = "0" ] || fail "generator exit $generator_status"
[ -s jprogram.bb ] || fail "generator wrote no jprogram.bb"
to_run="$(tr -d '\r' < "$object_dir/generator.out" | grep -E '^Blitz3D static initializers to run: [0-9]+$' | grep -o -E '[0-9]+$')"
key_line="$(tr -d '\r' < "$object_dir/generator.out" | grep -E '^Blitz3D check key: [0-9a-f]{32}$')"
[ "$(echo "$to_run" | grep -c -E '^[0-9]+$')" = "1" ] || fail "generator printed no single to-run line"
[ "$(echo "$key_line" | grep -c .)" = "1" ] || fail "generator printed no single check key line"
# The classes the program has, so an optional dependency adder adds only classes no file defines
grep -h -o -E "^; j(class|interface) [A-Za-z0-9_]+" -r --include='*.bb' . | grep -o -E '[A-Za-z0-9_]+$' | sort -u > "$object_dir/defined.txt"
cp jprogram.bb "$object_dir/"

# A class no file of the program defines, a member or virtual method no class of the program has, or a variable a
# function does not declare (Blitz3D silently makes it a new local): the module fails
stubbed="$(tr -d '\r' < "$object_dir/generator.out" | grep -c -E '^Blitz3D (missing class|unresolved|undeclared):')"
[ "$stubbed" = "0" ] || fail "$stubbed generator findings (missing class / unresolved / undeclared)"

# blitzcc without -c: parse, generate, translate and assemble the whole program, then run it in memory (no executable is
# written). It stops at the first compile error and prints "file":line:column:line:column:message before "Executing...".
run_flags=()
for flag in "${compiler_flags[@]}"; do
    [ "$flag" = "-c" ] || run_flags+=("$flag")
done
run_seconds="${BLITZ3D_RUN_SECONDS:-2700}"
"$(cygpath -u 'C:\Windows\System32\WindowsPowerShell\v1.0\powershell.exe')" -NoProfile -NonInteractive -ExecutionPolicy Bypass -File "$(cygpath -w "$runner")" \
    "$(cygpath -w "$compiler")" "$(cygpath -w "$short_tree")" "$run_seconds" "${run_flags[*]}" < /dev/null
status=$?
output="$(cat jcompile.out jcompile.err 2>/dev/null | tr -d '\r')"
echo "$output" | grep -E '^"' | head -50
if ! echo "$output" | grep -q '^Executing\.\.\.$' || echo "$output" | grep -q -E '^"'; then
    fail "blitzcc compile failed (exit $status)"
fi
if [ -f jrunerror.txt ]; then
    echo "Blitz3D runtime error: $(tr -d '\r' < jrunerror.txt | head -3 | tr '\n' ' ')"
fi
[ -f jrun.out ] || fail "no run output (blitzcc exit $status)"
tr -d '\r' < jrun.out > "$object_dir/run.out"
reports="$(grep -c -E '^Blitz3D static initializer [A-Za-z0-9_]+__clinit left exception .* \(reset\)$' "$object_dir/run.out")"
grep -E '^Blitz3D static initializer .* left exception .* \(reset\)$' "$object_dir/run.out" | head -2000
grep -E '^Blitz3D static initializers run: ' "$object_dir/run.out" | tail -1
[ "$status" = "3" ] && fail "Blitz3D runtime error dialog (run ended)"
[ "$status" = "124" ] && fail "timeout after $run_seconds s"
[ "$status" = "0" ] || fail "blitzcc exit $status"
# The last three non-empty lines must be exactly the end line, this generation's key line and the count line
last3="$(grep -v -E '^[[:space:]]*$' "$object_dir/run.out" | tail -3)"
expected="$(printf '%s\n%s\n%s' "Blitz3D program initialized" "$key_line" "Blitz3D static initializers run: $to_run ($reports left an exception)")"
if [ "$last3" != "$expected" ]; then
    fail "the last three run lines are not the end, key and count lines (to run $to_run, $reports reports; last: $(echo "$last3" | tail -1))"
fi
echo "Blitz3D run checked: $artifact ($to_run static initializers, $reports left an exception)"
echo "Blitz3D compiled: $artifact"
exit 0
