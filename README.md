# Lacky Visuals

Client-side Fabric starter for Minecraft 1.21.11.

## Cloud build (no local Java, Gradle, or IDE required)

1. Create a free GitHub account at https://github.com/.
2. Create a new repository named `LackyVisuals`.
3. Upload the contents of this folder to the repository (keep the `.github` folder).
4. Open the repository's **Actions** tab.
5. Select **Build Lacky Visuals**, then **Run workflow** (or wait for the first push build).
6. Open the successful workflow run and download the `lacky-visuals-jar` artifact.
7. Extract the downloaded artifact ZIP. Put the `.jar` in your Minecraft `mods` folder.

The current source is an early GUI scaffold, not the complete ten-feature client. The build workflow compiles the project; it does not implement unfinished modules automatically.

## Requirements
Minecraft 1.21.11, Fabric Loader, Fabric API 0.141.7+1.21.11, Java 21 (on the build runner).

## Local build
If you ever want to build locally, use JDK 21 and Gradle 8.14.3:
`gradle build`.
