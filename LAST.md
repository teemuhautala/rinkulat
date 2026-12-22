# Last session

**Date:** 22.12.2026

**What changed:**
Configured release AdMob app and banner IDs in Gradle. Debug keeps Google sample IDs. Updated the release checklist.

**Verification performed:**
- Tests, debug APK, release bundle and release lint passed. Both merged manifests, generated BuildConfig fields and packaged banner IDs matched their build type.
- `~/bin/build_apk.sh` regenerated the debug APK.

**Known issues / follow-ups:**
- Consent and audience configuration remain open. No live ad requests were tested.

Previous session:

**Date:** 22.12.2026

**What changed:**
Added a [1.0 release plan](RELEASE_PLAN.md) and linked it from README and TODO. It covers the production review findings, implementation order, test evidence and release decision. No app or build configuration changed.

**Verification performed:**
- Checked local documentation links and the task list. The Android verification results in the plan are from the preceding readiness review.

**Known issues / follow-ups:**
- Record audience, advertising, signing ownership and save behavior decisions in section 1. Pause and usability work can proceed independently.

Previous session:

**Date:** 21.12.2026

**What changed:**
Added synthesized water sounds with Android SoundPool. Each pump loops independently with slight pitch variation and a 90 ms tail for short taps. Winning in either mode replaces the pumps with a three-second drain. Timeouts skip the drain. Pausing stops playback.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` passed.
- Decoded both Ogg clips, checked their durations and peaks, and verified both are packaged in `build_output/Rinkulat-debug.apk` after running `~/bin/build_apk.sh`.

**Known issues / follow-ups:**
- Listen on a phone to check rapid taps, sustained and simultaneous pumps, and the drain against the animation.

Previous session:

**Date:** 19.12.2026

**What changed:**
Moved level 10's whirlpool from 35% to 30% down the chamber and increased its radius from 0.22 to 0.24. The swirl peaks at half the radius and fades faster toward the pegs. The split current is unchanged.
After a second adjustment, the whirlpool sits 28% down the chamber with the same radius and flow.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` passed, including a new test that isolates the swirl from the split current.
- `~/bin/build_apk.sh` generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Play-test level 10 on a device to check the difficulty.

Previous session:

**Date:** 06.12.2026

**What changed:**
The levels 1–5 coral is now a generic `Prop` with a `PropKind`, set per level through `LevelLayout.prop` (`PropSpot`). Each chapter gets its own prop:
- Starfish in 6–10, on nozzles 2/1/1/0/2. It clings for about 0.3 s, is lighter and drifts more, and rests on any two arms.
- Satellite in 11–15. It starts adrift, feels the planets' pull and passes through wormholes.
- Valve in 16–20, on nozzles 0/1/2/0/1. About 1.2 s of strong jet pressure, added up across presses, unscrews it and turns its red handwheel. Once free it is heavy brass.

All props now also bounce off obstacles. Per-kind tuning is in `CORAL_/STARFISH_/SATELLITE_/VALVE_PHYSICS`.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` passes. New tests cover prop kinds per chapter, starfish detach and settle, satellite pushed by a jet, and valve partial loosening across presses.
- `~/bin/build_apk.sh` generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Play-test the new props on a device: drawing size and look, starfish and valve break times, and satellite drift speed.
- The tilt parallax from earlier today also still needs a device check.

Previous session:

**Date:** 06.12.2026

**What changed:**
Added a tilt parallax to the chamber background. The themed scenery shifts by up to 0.025 world units when the tilt changes, then eases back to center over about 1.8 s. It is drawn 5% enlarged so its floor- and wall-anchored pieces stay covered. Water, particles, jets, pegs, rings and the glass glare don't move. Tuning constants (`PARALLAX_*`) are in `RinkulatScreen.kt`.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` passes.
- `~/bin/build_apk.sh` generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Test strength and direction on a device. To reverse the direction, flip the sign of `PARALLAX_GAIN`.
- A portrait/reverse-portrait flip may cause a brief shift that settles within about 2 s.

Previous session:

**Date:** 18.11.2026

**What changed:**
Loose coral now bounces off stick shafts, tips and their rounded support blocks using its own circular collision radius and the existing bounce strength. It stays outside ring-catching and stacking logic. Collisions also run during the win drain, and use the peg frame for shape and surface velocity.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes. New tests cover shaft sides, tips, support sides, bottoms and rounded corners across levels 1–5, both in water and during draining, plus recovery from an overlapping support.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Device play-test coral bounce and the revised attachment/weight tuning.

Previous session:

**Date:** 18.11.2026

**What changed:**
Tuned the coral on levels 1–5: its own jet must reach 85% strength (about 0.23 seconds from rest) before it breaks loose. Short taps leave it attached. Loose coral now has a 1.2 gravity multiplier and drag of 2, making it less responsive to streams and faster sinking than rings (still-water terminal speed about 0.66 world units/s).

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes, including coral short-tap/pressure decay, detachment/settling and relative sinking/stream response tests.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Device play-test the revised coral attachment and weight.

Previous session:

**Date:** 18.11.2026

**What changed:**
Added a small decorative coral to levels 1–5. It sits on one bottom nozzle: center on levels 1 and 4, left quarter on 2 and 5, right quarter on 3. Pressing that nozzle's button breaks it loose. It then rides the water flow, tumbles in the streams, sinks slowly, and settles upright on the floor where it lands. Rings pass through it. During the win drain it drops through the dry part of the chamber, and restarting puts it back on its nozzle.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes, with 2 new coral tests in `ChamberWorldTest`.
- A temporary probe on level 1, since removed: a 0.2 s tap lifted the coral about two thirds of the chamber height, longer holds carried it to the top, and it settled upright 7–10 s after release.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Not seen on a device yet: size, colour and tuning need a play-test.

Previous session:

**Date:** 17.11.2026

**What changed:**
Moved the level 10 vortex up another 10% of chamber height, from 45% to 35% of the chamber height.

**Verification performed:**
- `/home/dreamr/bin/build_apk.sh` — successful; generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- None known.

Previous session:

**Date:** 16.11.2026

**What changed:**
Reduced level 10's vortex radius from 0.28 to 0.22 world units and moved its center from the chamber midpoint to 45% of chamber height.

**Verification performed:**
- `/home/dreamr/bin/build_apk.sh` — successful; generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Device play-test the revised vortex size and position.

Previous session:

**Date:** 16.11.2026

**What changed:**
Removed level 10's three obstacles and added a local clockwise vortex at the center, alongside the existing split current. Rings passing near it pick up tangential liquid flow, and an animated swirl shows its position and direction. Updated the level table and layout regression expectation.

**Verification performed:**
- `/home/dreamr/bin/build_apk.sh` — successful; generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Tune the vortex strength and radius with device play-testing.

Previous session:

**Date:** 16.11.2026

**What changed:**
Swapped the map placements for levels 7 and 8: level 7 now has three obstacles, and level 8 has one obstacle with a rightward current. Saved scores and progress remain attached to level numbers.

**Verification performed:**
- `/home/dreamr/bin/build_apk.sh` — successful; generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- None known.

Previous session:

**Date:** 16.11.2026

**What changed:**
Long-pressing an enabled level tile opens the score list for that mode. Free-play selects the tile's level; Challenge opens its Challenge scores. A normal tap still starts the level. Locked tiles remain disabled outside debug builds.

**Verification performed:**
- `/home/dreamr/bin/build_apk.sh` — successful; generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- None known.

Previous session:

**Date:** 08.11.2026

**What changed:**
Closed the upside-down cheat. Tilt is now converted using the actual display rotation, and the vertical gravity is clamped so it never points up the screen. Turning the device 10° past sideways (with at least 0.3 g in-plane) requests the opposite portrait orientation, so the whole app flips with the device. Landscape is never requested, and the manifest still starts in portrait. Smoothed gravity is kept in device axes so a flip never blends two screen frames, and shakes use the same conversion.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes; 89 tests in each variant, 4 of them new in `TiltSensorTest`.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.
- Pixel 7a emulator with the virtual accelerometer, in Free play level 1:
  - Upright stayed at 0°, 95° stayed at 0° with rings sliding sideways and not rising, and 105° flipped to 180°.
  - Upside down stayed at 180°, 95° the other way stayed at 180°, and back upright flipped to 0°.
  - The level kept running through every flip, with the same process ID.
- Installed on the Samsung SM-S931B over the bridge after it reconnected.

**Known issues / follow-ups:**
- Not checked by physically turning a real device. The rotation animation speed and how the flip feels mid-level need a hand test.
- Android 16+ large screens may ignore the orientation request. Gravity stays safe there, but the screen won't flip.

Previous session:

**Date:** 07.11.2026

**What changed:**
Added a win animation. When all rings have settled, the water drains over 3 seconds and then the result card appears over the dry chamber. Scores and progress are saved at the moment of the win, so the animation doesn't affect the score and closing the app during it loses nothing. Running out of time skips it. Rings stay locked on their pegs while moving pegs keep moving. Any fish already in the level swims out through its nearer side wall while staying underwater. Upside-down levels drain toward the top. Returning to the menu or level grid restores the water.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes; 85 tests in each variant, 11 of them new.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.
- Pixel 7a emulator: checked recordings of levels 1, 8, 13 and 20 using a temporary hook that started the drain 2 seconds into a level. The hook has been removed.

**Known issues / follow-ups:**
- The real win-to-card path is only covered by unit tests; it has not been seen on a device.
- The hook started the drain with rings loose, so rings stacked on pegs during the drain have not been seen on screen.
- Not checked on the Lenovo tablet, which disconnected; it still has the previous build.

Previous session:

**Date:** 04.11.2026

**What changed:**
Fixed the narrow layout on tablets. The HUD and toy case were capped at 480 dp; they now fill the screen width. The chamber keeps its 2:3 ratio and is limited by height, so on the 800×1280 dp Lenovo it grows to about 585 dp wide inside a full-width case. Button strips take 8% of the case height (70 dp minimum, so phones are unchanged) and match the chamber width so buttons stay over their nozzles, except where that would go below 340 dp on short phones. Overlay cards keep their 420 dp cap.

Moved the ad banner from the bottom to the top of the start screen and level grid. Its 50 dp height is now reserved before the ad loads, so the HUD does not shift under a tap. Settings and gameplay still have no banner, so the HUD moves up when entering them.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.
- Installed on a Lenovo TB-X306X (Android 10); checked the start screen, Free-play grid and level 15 from screenshots.
- Banner move: rebuilt, reinstalled on the same tablet, checked the start screen and Free-play grid from screenshots with the test ad loaded.

**Known issues / follow-ups:**
- Not re-checked on a phone; the sizes work out the same there by calculation.
- Android 16+ tablets may ignore the portrait lock (see `TODO.md`).
- The level grid's scroll area stays at 420 dp, so level 16–20 needs scrolling even on a tablet with spare height.

Previous session:

**Date:** 30.10.2026

**What changed:**
Challenge and Free play now open the same chapter-based level grid. Removed the main-screen level selector. Challenge has a Continue button for the remembered level and marks that tile; selecting any available tile opens its Challenge intro. Free play retains its best-time tiles and starts immediately. Normal-build locks and debug access remain.

Added a Settings gear at the top right of the start screen. Settings offers a combined progress/score reset with a confirmation dialog and completion message. Reset removes unlocks, remembered Challenge level, both score lists and Free-play best times in one preference edit, resets in-memory gameplay state, and preserves the player name. Cancelling or leaving Settings does not reset records. Back navigation returns from grids/Settings to the menu; Settings does not display an ad banner. The grid scroll area shrinks to leave room for Continue and Back on shorter screens.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes; 74 tests in each variant.
- Regression tests cover both grid routes, locked/invalid selection, remembered-level persistence, leaving Settings unchanged, and reset in memory and after repository/ViewModel reload, including pending score-name cleanup and preserved player name.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Not checked on a device. Verify grid sizing, Settings access and reset confirmation/cancellation visually.

Previous session:

**Date:** 30.10.2026

**What changed:**
Challenge start arrows now select every unlocked level instead of chapter checkpoints. Starting a level remembers it across app restarts; winning immediately remembers the next level, capped at the final level. Returning to the menu restores that continuation point, and browsing arrows alone does not save a new position. Retry restarts the current level with fresh rings, timer and run score; directly advancing retains the current run score. Existing saves default to their highest unlocked level. The new `last_challenge_level` preference leaves all existing keys and saved scores intact.

Free play remains limited to unlocked levels in normal builds and never changes Challenge continuation. Debug selection and swiping remain available; swipe practice runs cannot change saved progress or unlocks, including after Retry. Five-level chapters still define themes and difficulty. Added Robolectric tests for the ViewModel and preference persistence.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes; 72 tests in each variant.
- Regression coverage includes individual selection/wrapping, save fallback and bounds, quitting/losing/retry, immediate continuation after a win, score accumulation on Next, earlier-level replay, final completion, Free-play locks and isolation, and debug practice retry.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Not checked on a device. Play-test selection and continuation after force-closing the app.
- Continuation restores the level only; physics, countdown and accumulated run score are not restored.

Previous session:

**Date:** 29.10.2026

**What changed:**
Bubbles now rise opposite the gravity direction used by rings instead of always toward screen-top. This follows device tilt, respects upside-down layouts, and naturally weakens when the device lies flat. In weightless space levels, bubble buoyancy and liquid-flow motion are scaled to 12% speed. Non-bubble particles retain their existing movement.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes; 65 tests in each variant.
- New regressions cover upright, inverted, sideways, diagonal and flat device gravity; upside-down layouts; slow motion in all space levels with/without streams; and recycling across all chamber edges.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Not yet checked on a device. Play-test tilt response and space-level speed.

Previous session:

**Date:** 29.10.2026

**What changed:**
Reproduced the fish crossing into the peg gap: target selection chose the highest ring across both pegs, even when the other peg was closer. It now chooses the nearest accessible stack, takes its exposed ring, and approaches from the nearer side. That side stays fixed while following the ring.

Removed the misleading one-hit attack retreat. Preserving the original three-hit rule, the first two hits now show a brief body-color flash and faster tail beats while the fish holds its ground. The third hit within one second clears the target, starts the escape swim, and starts the full 30-second cooldown. Roaming fish still evade individual streams and cannot acquire a target while escaping.

Earlier level-6 eligibility, immediate Free-play appearance, halfway Challenge appearance, focused stream/range rules and ten-second pull remain. Rings sink normally until actual fish contact, and can settle again if contact is lost.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes; 62 tests in each variant, including twenty-one fish tests.
- Reproduced the occupied-pegs approach failure before fixing it. Frame-driven tests now verify outside approaches from either edge with both pegs occupied, and actual button bursts with jet ramp-up: hold ground on hits one/two, retreat on hit three, no reacquisition for 30 seconds.
- Existing focused-cone, range, ring-pull, reset, moving-peg and cooldown tests pass.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Not verified on a device. Play-test the nearest-stack behavior and the distinction between hit feedback and successful retreat.

Previous session:

**Date:** 28.10.2026

**What changed:**
Added the experimental fish to every Challenge level at half time. Animated fish targets caught rings, gives up after three distinct stream contacts in one second, or steadily pulls its target along the peg and drops it from the tip at ten seconds. The pull follows hanging and moving pegs; scaring the fish mid-pull leaves the ring attached to settle again. Both outcomes start 30 seconds of roaming, with faster curved escape from streams. Free play remains unchanged.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes, including seven fish regression tests in both build variants. New full-physics tests verify progressive pull, tip release on normal/hanging/moving pegs, and settling after a mid-pull scare.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.

**Known issues / follow-ups:**
- Not play-tested on a device. Tune visibility, burst difficulty and swimming speed.

Previous session:

**Date:** 28.10.2026

**What changed:**
Attracting orbs in levels 12–15 now have dark violet shading, a subtle rim/highlight and a lavender attraction halo. Earlier obstacles retain their pale appearance. Verified with `assembleDebug` and regenerated the APK; visual appearance has not been checked on a device.

Enabled the full set of ten push controls in every Mechanicals level (16–20). Swapped levels 16/17 and 18/19: sliding rails, rocking brass, clockwork, turning cogs, full revolution. Updated existing layout and motion tests and the README. Levels 19 and 20 now also rise/fall ±0.10 world units in opposite phases (about 8.4 seconds per cycle), preserving their swing/full rotation. Moving-frame physics includes vertical velocity for catches, collisions and attached rings.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.
- Regression tests cover opposite vertical phases, travel bounds, preserved peg length, reset, moving-tip catches, attached stacks and full-rotation clearance.
- Not play-tested on a device.

**Known issues / follow-ups:**
Saved best times remain tied to level numbers. Play-test the revised order and full controls; see `TODO.md`.

Previous session (27.10.2026):

**Date:** 27.10.2026

**What changed:**
Added chapter 4, Mechanicals (16–20), copying the jet layouts from 1–5 with 10 rings / 2:30 and checkpoint 16. Levels 16/18 rock pegs around their bases, 17 slides them sideways, 19 combines both. Level 20 now uses continuous 360° rotation with fixed bases, shorter 0.18-unit pegs, 0.4 rad/s speed and a 45° offset between pegs. Swept outlines stay clear of each other and the walls; each short peg holds 9 rings. Steampunk scenery uses brass gears, copper pipes, riveted panels and a pressure gauge. Peg-frame physics keeps catching, mount/shaft collisions, stacking, ring orientation and release aligned with the moving pegs. Restart resets movement phase. Earlier levels retain stationary pegs.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes; 40 tests in each debug/release suite.
- `~/bin/build_apk.sh` — generated `build_output/Rinkulat-debug.apk`.
- New regressions cover motion bounds/reset, moving-tip catches, solid rotated mounts, release and winning with moving stacks; level 20 also checks multiple full turns, constant phase, smooth angular velocity, full swept clearance and capacity.
- Not play-tested on a device.

**Known issues / follow-ups:**
Play-test movement speeds, difficulty and scenery contrast; see `TODO.md`.

Previous session (23.10.2026):

**Date:** 23.10.2026

**What changed:**
Added an AdMob banner (`play-services-ads` 25.4.0) at the bottom of the screen, below the game area, on the start screen and free-play level grid (`GamePhase.Menu`/`LevelSelect`); it disappears when a game starts. Overlays live in a box above it so they never cover it. `MobileAds.initialize` runs on a background thread in `MainActivity`. The manifest has the `APPLICATION_ID` meta-data. Both the app ID and the banner unit ID are Google's sample/test IDs.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — passes.
- `~/bin/build_apk.sh` — `build_output/Rinkulat-debug.apk`.
- Not checked on a device.

**Known issues / follow-ups:**
See `TODO.md` (real ad IDs, consent).

Previous session (20.10.2026):
Level 15 is now "Wormholes": the center planet became a wormhole mouth at (0.5, 1.0) with its twin mirrored to (0.5, 0.5), on the other side of the pegs. Rings entering one mouth exit the other with unchanged velocity (`ChamberWorld.travelThrough`, `Ring.wormholeExit` prevents bouncing back). The two side planets stay. Levels 12–15 were also made weightless like level 11 earlier in the day.

Levels 12–15 no longer have currents; their obstacles now attract nearby free rings like small planets (`LevelLayout.attractingObstacles`, `ChamberWorld.obstaclePull`, `ATTRACT_ACCEL` 1.4 / `ATTRACT_REACH` 0.18), drawn with a faint halo. Follow-up: level 12 switched to normal gravity and level 14 got two attracting obstacles, so 12–15 are all distinct again (12 normal + 1, 13 upside down + 1, 14 upside down + 2, 15 upside down + 3). Then 12–15 were made weightless like 11 (same `WEIGHTLESS_GRAVITY`).

Shakes and nudges now move the rings: `TiltReading` also carries device linear acceleration (`shakeX/Y`), which `ChamberWorld` applies opposite to the motion. Strength is `SHAKE_RESPONSE` (0.6) × the chapter's `shake` multiplier (1 for levels 1–10, 2.5 for 11–15). Previously nothing reacted to shakes; only the smoothed gravity sensor was read.

Level 11 is now a weightless level (normal orientation, full jets, gravity scaled to `WEIGHTLESS_GRAVITY` = 0.12 of the tilt reading so rings float but tilt still steers them and caught rings still settle). The upside-down levels moved up to 12–15 and the old level 15 was dropped.

Earlier (16.10.2026):
Map extended to 15 levels. Levels 8–10 are now normal-gravity three-obstacle levels (plain, + current right, + split currents); the upside-down levels moved to chapter 3 (11–13) with two new ones (14: three hanging obstacles + current left, 15: + split currents). Chapter 3 uses a new space theme (starfield, ringed planet, moon) and 10 rings / 2:30. `LevelLayout.obstacle` became `obstacles: List<Obstacle>`.

Earlier (15.10.2026):
High-score names: when a score places, the result card shows a name field prefilled with the last name used (`player_name`); the name is saved onto the entry when the player leaves the card. Score lines now have a 4th name field (old 3-field lines still decode). Free-play times are kept as a top 10 per level, and the Scores free-play tab has ‹ Level N › arrows.

Progression rework. Levels now carry a map `number` in `LevelLayout.LEVELS`; theme, rings and time come from the 5-level chapter the number falls in (`Tiers.CHAPTERS`), so moving a level is a number change. Rings go 5→10 (+1 per level, then held at 10), time 1:00 → 2:30 (+10 s per level); defaults 10 rings / 2:30 past the defined chapters. Levels 6–10 use a new blue sea theme (colors, buttons, seaweed/starfish/shell, light rays); the theme also tints the HUD and cards.

Challenge runs start from an unlocked checkpoint (1, 6, …) chosen with arrows under the Challenge button. Reaching a level unlocks it (stored as `highest_level_reached`). Free play opens a level grid showing locks and best time per level (`free_play_best`); debug builds can start locked levels. Level swiping is now debug-only.

Previous session (11.10.2026):
Swiping the chamber now also changes level in challenge mode (play-testing aid): it jumps straight into the level with its real ring count and time. A run that used swiping is a practice run and its score isn't saved.

Menu card removed: the app opens on the toy with Challenge (formerly Tiers) and Free play buttons and a scores (star) icon in the top bar; the home icon returns there. Cards, scores and the top bar use the toy's orange gradient and case edge. `GameMode.Tiers` was renamed `GameMode.Challenge`; the SharedPreferences key `tier_scores` is unchanged so saved scores survive.

Jet schedule revised: 1 bottom → 3 bottom → +top center → +top ¼/¾ and aimed bottom corners → +aimed top corners. Jets never change once they appear; corner jets always aim at the chamber center.

Chamber view is now locked to the simulation's 1:1.5 aspect (previously the world was bottom-aligned in a taller canvas, so the visible center and walls didn't match the physics). HUD is fixed-height with icon buttons (material-icons-core added). Unused button slots are blank.

Tier buttons now accumulate (ending with 5 bottom + 5 top), every level uses the same fixed-size top and bottom strips with 5 equal slots, and from level 5 the corner jets aim at the chamber center.

Free play now doubles as a level tester: swipe the chamber left/right to switch to the next/previous tier layout (10 rings, instant reset, wraps 10↔1). The chosen level sticks across restarts and is shown in the HUD; best times record the level.

Tier levels now each change the toy (see the README table): 1 big jet → 2 bottom jets → +top jet → 4 corner jets → angled corner jets → obstacle → current right → upside down with hanging pegs → current left → split currents. Each jet has its own button in strips above/below the chamber (multi-touch). Free play keeps the classic single jet.

Added a start menu with two modes. Tiers: level 1 has 5 rings and 60 s, each level adds 2 rings and 10 s, up to level 10 (23 rings; pegs hold 12 each, 24 total, derived from peg length / stack height). The countdown starts when the player taps Start on the level card. Level score = 100 × rings + 10 × whole seconds left; the run total is saved when time runs out or all tiers are cleared. Free play keeps 10 rings with the timer starting at the first caught ring; win times are saved. A scores view (top 10 per mode, newest entry highlighted) opens from the menu and from the end-of-run cards.

Earlier in the day: project created; extra idle tumbling; peg friction; second (roll) tumble axis with position-dependent jet spin; free-play timer starts at first caught ring. The clock now stops only when every caught ring has settled onto its stack.

**Verification performed:**
- `env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug` — 34/34 unit tests pass.
- `env -u ANDROID_SDK_ROOT ~/bin/build_apk.sh` — signed debug APK at `build_output/Rinkulat-debug.apk`.
- Not yet play-tested on a device.

**Known issues / follow-ups:**
See `TODO.md`.
