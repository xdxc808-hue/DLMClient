# DLMClient FPS — Fabric 1.21.4

A small client-side Fabric mod. Press **N** in-game to toggle reduced particle rendering; pressing N again restores your previous particle setting.

## Requirements
- Minecraft 1.21.4
- Fabric Loader
- Fabric API for 1.21.4
- Java 21

## Build the JAR with GitHub Actions (no local Gradle install)
1. Create a new **public or private** GitHub repository.
2. Upload the contents of this folder to the repository root (the `.github` folder must also be uploaded).
3. Open the repository's **Actions** tab and enable Actions if GitHub asks.
4. Select **Build DLMClient** and press **Run workflow**. Alternatively, pushing to `main` or `master` starts a build automatically.
5. When the run finishes successfully, open it and find **Artifacts** at the bottom.
6. Download `DLMClient-FPS-1.21.4.zip`, extract it, and put the `.jar` inside your Minecraft `mods` folder.

The build artifact is a ZIP containing the compiled mod JAR. It is not the source ZIP.

## In-game
Press **N** to switch particles to Minimal. Press **N** again to restore the particle setting that was active before enabling the feature.

This first version optimizes particles only. It does not hide other players or alter combat/gameplay logic.
