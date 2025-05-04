#!/bin/bash
echo "Starting to build"
chmod +x gradlew
./gradlew bootJar
echo "Finished the build"