#!/usr/bin/env bash
#
# Tests OfficeTemplate on this computer: the zip holds exactly the application's files, and an
# application from it builds and passes its tests against OfficeBuild's platform.
# Every repository is built first, with its build-local.sh, as OfficeBootstrap's
# build-all.sh does, so this tests against what was built here.

set -euo pipefail
cd "$(dirname "$0")"

mvn -B -f release/pom.xml package
release/check.sh
(cd tests && pnpm install --frozen-lockfile && pnpm exec playwright install chromium)
# The platform built beside this, as its version moves on with each release of OfficeBuild
PLATFORM="$(sed -n 's|.*<revision>\(.*\)</revision>.*|\1|p' ../OfficeBuild/platform/pom.xml)"
mvn -B "-Dofficebuild-version=$PLATFORM" verify
