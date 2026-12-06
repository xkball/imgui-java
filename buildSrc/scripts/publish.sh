#!/bin/bash

set -euo pipefail
cd "$(dirname "$0")/../.."

./gradlew :imgui-binding:publishImguiPublicationToXkballRepository

for platform in windows linux macos; do
    ./gradlew :imgui-binding-natives:publishImguiPublicationToXkballRepository "-PdeployType=$platform"
done
