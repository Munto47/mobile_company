#!/usr/bin/env bash
set -euo pipefail
BASEDIR=$(dirname "$0")/..
pushd "$BASEDIR" > /dev/null
mvn -f backend/pom.xml clean package -DskipTests
popd > /dev/null
docker compose build
