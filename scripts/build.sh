#!/bin/bash
echo "Starting to build"
docker compose up
chmod +x gradlew
./gradlew build
echo "Finished the build"
docker compose down