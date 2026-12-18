# Cyber Implants (Fabric, Minecraft 1.21.11)

1. Fill `yarn_mappings` and `fabric_version` in gradle.properties (see comments there).
2. Gradle wrapper is not included: copy it from your old kaloed project, or run `gradle wrapper --gradle-version 9.2.1`.
3. `./gradlew build` -> build/libs/implants-0.1.0.jar. Needs Java 21 and Fabric API in the mods folder.
4. `./gradlew runClient` to test.
