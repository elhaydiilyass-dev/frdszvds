DANAN BLACK EDITION  -  NeoForge 1.21.1 addon for Create 6
===========================================================

HOW TO BUILD (no wrapper needed)
1. Put this whole folder in a GitHub repo and push.
2. Open the repo's "Actions" tab. The "Build mod jar" run builds it.
3. When it is green, open the run and download the "mod-jar" artifact.
   Use the jar that does NOT end in "-sources".
4. If the run is red, open it, copy the red error lines, and send them back.

CONTENT
- Banana Ore / Deepslate Banana Ore drop Bananium. Bananium Nugget, Bananium
  Block, Bananium Sheet (Create press).
- Banan Oil (Mixer + Basin: 8 Bananium, 4 sugar, 500 mB water -> 1000 mB).
- Danon Banan (Mixer + Basin: 500 mB Banan Oil + 500 mB milk -> 250 mB).
- Tirirum: stone block generated in caves; Crushing Wheels give Bananium
  Nugget (40%) and Bananium (40%).
- Danane Engine: burns Banan Oil, 32 RPM, 16,384 su total. 8000 mB tank, burns
  10 mB per second. Redstone stops it. Fill it with a bucket or pipes.
- Rotary Danan Engine / Tirirum Turbine / Tirir Charger (no fuel).

STRESS NOTE
Create stores capacity per RPM; goggles show capacity x RPM. The engines return
(16384 / RPM) per RPM, so goggles show 16,384 su in total.

NOT DONE
- No engine animation (no renderer) and no engine sounds are hooked up;
  sounds.json and the sound files are only there for later.
- No goggle tooltip yet (the lang keys exist).
- This project has NOT been compiled or run. See the build steps above.
