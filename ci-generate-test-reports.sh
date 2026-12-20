#!/bin/sh

# Make the script to abort if any command fails
set -e

# Print the commands as it is executed. Useful for debugging
set -x

./mvnw surefire-report:report-only surefire-report:failsafe-report-only

find . -path '*/target/*' -name '*.html'

mkdir -p test-reports

cp -r target/reports/* test-reports/ 2>/dev/null || true