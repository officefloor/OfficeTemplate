#!/usr/bin/env bash
#
# Checks the template's zip holds exactly the application's files: everything
# Git tracks, apart from release/, .github/, build-local.sh and test-local.sh,
# which are only for the template.
#
#   mvn -f release/pom.xml package && release/check.sh

set -euo pipefail
cd "$(dirname "$0")/.."

ZIP="$(ls release/target/template-*.zip)"
expected="$(git ls-files | grep -v -e '^release/' -e '^\.github/' -e '^build-local\.sh$' -e '^test-local\.sh$' | sort)"
actual="$(unzip -Z1 "$ZIP" | grep -v '/$' | sort)"
if [[ "$expected" != "$actual" ]]; then
	echo "The template's zip does not hold exactly the application's files:" >&2
	diff <(echo "$expected") <(echo "$actual") >&2 || true
	exit 1
fi
if ! unzip -Z "$ZIP" run-local | grep -q '^-rwx'; then
	echo "run-local must stay able to run" >&2
	exit 1
fi
echo "$ZIP holds exactly the application's files"
