#!/usr/bin/env bash
#
# Builds OfficeTemplate on this computer, packaging the template as one zip into the local Maven
# repository, where OfficeBuild seeds applications from.
# Runs no tests: test-local.sh does.
#
# OfficeBootstrap's build-all.sh runs this for every repository, in order,
# then each test-local.sh. So this repository decides how it is built.

set -euo pipefail
cd "$(dirname "$0")"

mvn -B -f release/pom.xml install
