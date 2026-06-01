#!/bin/bash
# SmartPark Android build script
# Ensures Java 17 is used for compilation (required for Kotlin compatibility)

set -e

if [[ "$OSTYPE" == "darwin"* ]]; then
    export JAVA_HOME=$(/usr/libexec/java_home -v 17 2>/dev/null || echo "$JAVA_HOME")
fi

if [ -z "$JAVA_HOME" ]; then
    echo "Error: Java 17 not found. Please install Java 17."
    exit 1
fi

echo "Using Java: $JAVA_HOME"
java -version

./gradlew "$@"
