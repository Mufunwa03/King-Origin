King Origins Addon - Target: Origins-Reborn v2.10.0, Minecraft 1.21.7

This project targets Origins-Reborn v2.10.0 (compatible with 1.21.7).
What this archive provides:
 - origins/king.json: a JSON origin definition that Origins-Reborn will likely auto-load.
 - Event-driven ability implementations that enforce the requested behaviors.
 - A fallback: if Origins-Reborn isn't present or custom power factories are required, the plugin still works via /setking assignments stored in players.yml.
 - Best-effort reflective provider (KingOriginsProvider) to assist API integration. Replace with concrete Origins API calls if desired.

Build:
1. Update pom.xml dependencies to match your Paper and Origins-Reborn artifact coordinates if your build environment requires it.
2. Run `mvn package` to build the JAR.
3. Place the built JAR in the server's `plugins/` folder along with Origins-Reborn v2.10.0.
4. Restart server. If Origins-Reborn detects resources/origins/king.json it should show the origin in the GUI; otherwise use `/setking <player>` to assign the origin.

If you want, I can now:
 - Replace the reflective registration with concrete Origins-Reborn API code (I can attempt this using the Origins-Reborn 2.10.0 classes if you want me to try — it may require iterative fixes depending on exact API),
 - Or implement custom PowerFactory classes to register power types within Origins so the abilities are fully managed by Origins (recommended for clean integration).
