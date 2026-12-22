# TODO

Start with the [1.0 release plan and checklist](RELEASE_PLAN.md). The notes below provide extra gameplay and device test details.

- Add a text-free, whirlpool-like spinning water object that can spin rings; decide whether it should be an ambient effect across levels or a dedicated level mechanic.
- Play-test and tune the physics constants in `ChamberWorld` companion (jet strength/width, drag, catch tolerance, tumbling) on a real device.
- Check pump and drain volume on phone speakers, including simultaneous pumps. Consider a ring click on peg and a win jingle.
- Tier mode: playtest whether later levels (20+ rings) are too crowded in the chamber.
- Challenge continuation remembers the level across process death; accumulated run score and in-level physics are not restored.
- Rings currently can't be knocked off by other rings, only by the jet.
- Physics state is not saved across process death (rings reset on restart).
- Tune per-level twists on device: small jet strength/width, CURRENT_SPEED, obstacle position/size, how hard upside-down levels feel.
- Currents are only visible through drifting particles; consider an on-screen hint (arrows) for them.
- Level swiping is debug-only now; remove it entirely before release if not wanted.
- Play-test Mechanicals (16–20): tune peg rocking (±0.48 rad), sideways travel (±0.10), levels 19–20 opposite vertical travel (±0.10, 8.4-second cycle), level 20 full rotation (0.4 rad/s, 45° offset, 0.18-unit pegs), ring count/time (10 / 2:30), and scenery contrast on a device.
- Per-level best times are keyed by level number; after renumbering levels the old bests stay with the number. Consider clearing or migrating them once the map is final.
- Free-play times saved before per-level lists have level 0 and are no longer shown.
- Tune the three-obstacle positions (`SIDE_OBSTACLE_Y`, x 0.22/0.78) and level 15 (proposal) on a device.
- Tune `WEIGHTLESS_GRAVITY` (level 11): 0 would be truly weightless but caught rings would then never slide down to settle, so the level couldn't be won.
- Saved best times/lists are per level number: after the 15.10 → 16.10 renumbering, old level 8–10 times now show on the new three-obstacle levels.
- Tune shake feel on device: `SHAKE_RESPONSE`, chapter multiplier (2.5 for 11–15), dead zone/cap in `TiltSensor.kt`. Consider letting particles/liquid visibly slosh too, and whether shakes should knock caught rings off pegs.
- Tune `ATTRACT_ACCEL`/`ATTRACT_REACH`: levels 12–15 are weightless (gravity ~0.13), so the planets' pull (~1.2 at contact) dominates and rings stay stuck to a planet until a jet or shake frees them; consider a weaker pull on weightless levels.
- Play-test level 15 wormholes: mouth size (`WORMHOLE_RADIUS` 0.06), whether the mouth at (0.5, 0.5) sits too close to the hanging peg bases, and whether particles should also pass through.
- Advertising and consent decisions are tracked in [release plan section 2](RELEASE_PLAN.md#2-resolve-advertising-and-privacy).

- Play-test the level 6+ fish in Challenge and Free play: nearest-stack/nearer-side approach and stream coverage from center/quarter buttons throughout the lift, the 30-second wait after a successful three-hit scare, sinking rings during approach and loss of contact, first-two-hit feedback versus third-hit retreat, focused-burst difficulty, the stronger 0.65-second escape reaction, the 70%-height range cutoff, visibility, swimming speed, ring drops and moving-peg targeting.

- Play-test bubble buoyancy while tilting/rotating the device and the slow 12% bubble motion in space levels.

- Android 16+ large screens (sw ≥ 600 dp, targetSdk 36) ignore `screenOrientation="portrait"`, so the app can run in landscape there, where the height-limited chamber is small. Not checked on such a device; decide whether to add a landscape layout or opt out. Gravity stays correct there: tilt uses the actual display rotation and never points up the screen.

- Play-test the win animation on a device: dry-chamber colours per theme (`DRY_CHAMBER_DARKEN`), fish exit timing (`FISH_EXIT_SPEED`) and whether 3 seconds feels right on repeated wins (there is no tap-to-skip).

- Play-test the levels 1–5 coral on a device: size and look against the garden scenery, how high a tap lifts it, sinking speed (about 7–10 s back to the floor), and whether it should also nudge rings or appear in later chapters.
