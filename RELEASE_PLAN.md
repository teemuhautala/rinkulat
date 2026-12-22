# Rinkulat 1.0 release plan

**Goal** — Ship all 20 levels on Google Play with reliable controls, understandable progression, accurate privacy disclosures and a tested recovery path for interruptions.

**Starting point, 22 December 2026** — The local release build passed 99 tests. Lint reported 0 errors and 30 warnings. The AAB was unsigned. The review found sample AdMob IDs, no consent flow and no in-app privacy policy. Device testing and Play Console status remain unverified. Repeat the checks on the final candidate.

## How to work through this list

Start with the decisions in 1. Work on 3 and 4 while advertising and store details are being settled. Complete the selected path in 2 before distributing a candidate with ads. Build in 5, test that same version in 6 and use the results for 7. Keep longer-term gameplay ideas in [TODO.md](TODO.md).

Check each item after its verification passes. For alternatives, record the selected path and mark the other one N/A. Record the version code, device or test environment, result and evidence in the test log below. Reopen affected checks when the build changes.

## 1. Decide the release scope

| Decision for the project owner | Record decision here | Affects |
|---|---|---|
| Intended age groups and launch countries | Open | Families review, ads, privacy and store listing |
| Ad-free launch or production AdMob | Production AdMob selected | Build contents and disclosures |
| Package ID, Play account and upload key owner | Open, current ID is `fi.dreamr.rinkulat` | Signing, distribution and testing eligibility |
| What survives process death | Proposed for 1.0 — restart the remembered level with a fresh timer and run score | Continue wording and save tests |
| Sound and vibration defaults, player name deletion and backup behavior | Open | Settings, stored data and privacy policy |

- [ ] Record the decisions above. Check Play Console production access and testing requirements early so tester recruitment can start in time.
- [ ] Identify the public support contact and privacy policy host. Keep credentials and signing material out of this document and the repository.

Obtain explicit approval before changing signing or release configuration, persistent keys or migrations, or manifest component registrations. Publishing a policy or uploading a build is a separate owner action unless authorized.

## 2. Resolve advertising and privacy

### Choose one advertising path

- **Ad-free** — N/A for the selected AdMob path.
- [x] **AdMob** — Separate production and sample IDs by build type in `app/build.gradle.kts`. Verified both merged manifests, generated BuildConfig values and packaged banner IDs on 22 December 2026.
- [ ] **AdMob** — Configure the audience and regional messages in AdMob. Apply any required child-directed or age-related settings before SDK initialization. Refresh consent information at launch, show required forms and gate initialization and banner requests on eligibility. Provide privacy choices in Settings when required.
- [ ] **AdMob** — Test first launch, returning users, acceptance, refusal, changed choices, unavailable forms, no fill and offline recovery with test ads. Verify no premature or duplicate requests and no blocked gameplay.

### Both paths

- [ ] Trace the final SDKs, permissions and data flows. Review `ScoreRepository.kt` for names, scores, best times, unlocks and continuation. Verify backup and restore, and that reset keeps the name as currently advertised. Implement and test a separate name-clear action if selected.
- [ ] Publish a policy covering actual data use, sharing, retention, deletion and contact details. Link it from Settings and Play Console. Verify the public link without signing in.
- [ ] Match Data safety, advertising ID, Contains ads, target audience, Families applicability and content rating answers to the final build. Review again after any SDK change.

References — [AdMob consent setup](https://developers.google.com/admob/android/privacy), [SDK data disclosures](https://developers.google.com/admob/android/privacy/play-data-disclosure), [Families](https://support.google.com/googleplay/android-developer/answer/9893335), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311) and [Data safety](https://support.google.com/googleplay/android-developer/answer/10787469).

## 3. Make interrupted games predictable

- [ ] Add pause and resume behavior in `GameViewModel.kt` and `RinkulatScreen.kt`. Handle Back and backgrounding during play. Freeze the clock, fish and physics, clear held jets and stop sounds. Resume without a time jump. Offer Resume, Main menu and Restart where supported.
- [ ] In `TiltSensor.kt` and `MainActivity.kt`, suspend sensor listeners while inactive and restrict screen wakefulness to play. Check that repeated resumes do not accumulate listeners or leave a pump active.
- [ ] Cover interruptions during the intro, active play, winning drain and score entry. Assert that a win saves once, a timeout skips the drain and resuming cannot duplicate scores or unlocks.
- [ ] Test rotation separately from process death. Verify the chosen Continue behavior after relaunch, including final-level completion. Keep Free play independent of Challenge progress.
- [ ] Add unit tests for the transitions and Compose device tests for pause, navigation, score entry, reset cancellation and confirmed reset. Verify on a phone with Home, screen lock and an incoming interruption.

## 4. Improve first play and controls

- [ ] Add sound effects, volume and vibration controls to `GameOverlays.kt`. Apply them to `GameSounds.kt` and pump haptics. Verify mute, rapid taps, simultaneous pumps, Bluetooth, drain playback and persistence after relaunch. Check that resetting progress preserves preferences.
- [ ] Add skippable, replayable How to play guidance. Demonstrate pumping, tilting and landing rings. Introduce the fish at level 6 with three separate hits within one second, then explain shaking, planets, wormholes and moving pegs as they appear. Keep instructions outside the timed portion.
- [ ] Give pumps meaningful accessibility labels and usable actions. Check TalkBack, touch targets, contrast in all themes, large text, keyboard visibility during name entry and play without shaking. Record remaining motion limitations.
- [ ] Test the two button strips and chamber in short windows, landscape, split screen and on tablets or foldables. Check tilt direction after rotation. Evaluate the Android game category and fix any clipped or unreachable controls. See [large-screen behavior](https://developer.android.com/develop/ui/compose/layouts/adaptive/app-orientation-aspect-ratio-resizability).

## 5. Build a release candidate

- [ ] Review lint findings and dependency changes. Prioritize compatibility and known defects. Treat monochrome icons, resource cleanup, R8, resource shrinking and baseline profiles as follow-ups unless testing shows a release issue. If enabling optimization, repeat release testing and retain mapping files.
- [ ] Confirm the package ID, available version code and version name. Have the owner configure the upload key, secure backup and Play App Signing. Keep secrets outside source control. See [Android signing](https://developer.android.com/studio/publish/app-signing).
- [ ] Run the following from the project root. Inspect test and lint reports under `app/build/reports/`. Resolve failures and document accepted warnings.

```sh
env -u ANDROID_SDK_ROOT ./gradlew test assembleDebug :app:lintRelease :app:bundleRelease
~/bin/build_apk.sh
```

- [ ] Sign the candidate through the approved workflow. Verify the AAB signature and expected upload certificate. Inspect the merged manifest, target API, permissions, SDKs and native library alignment. Confirm the production build is non-debuggable. The helper script produces a debug APK for development only.
- [ ] Install the signed candidate via internal testing. Verify locked levels are inaccessible and debug swipes cannot skip levels. Test both a fresh install and an update from a compatible earlier signed build if available.

## 6. Test the candidate

- [ ] Cover a small or lower-end phone, the minimum supported Android version (API 26), a current phone and a large-screen device. Use physical hardware for tilt, shake, sound and vibration. Record any coverage gaps.
- [ ] Play all 20 levels in Challenge and check Free play for each chapter. Test timeouts, retry, next level, final victory, score ranking, name editing, level selection, saved unlocks and reset after restart.
- [ ] Ask first-time players to play without coaching. Record attempts, time remaining, quits and confusing mechanics. Watch levels 1–3 for learning, 6 for fish defense, 10 for the whirlpool, 11–12 for weightlessness and the lowered planet, 13–15 for inversion and wormholes, and 16–20 for moving pegs. Retest any tuning in both modes.
- [ ] Run a 30-minute session with repeated restarts, multi-touch and screen transitions. Check frame pacing, memory growth, heat, battery use, audio glitches, crashes and hangs. Verify the menu and background do not keep the device awake.
- [ ] Repeat the privacy and offline checks from 2 on the distributed build. Review Play pre-launch results. Fix and retest crashes, lost progress, inaccessible controls and privacy failures before release.

### Test log

Duplicate the row for each test run. Keep personal information and tester names out of the log.

| Version code | Device / Android | Scenario | Result | Evidence or issue | Retest |
|---|---|---|---|---|---|
| — | — | — | Pending | — | — |

## 7. Publish and monitor

- [ ] Prepare the final title, short and full descriptions, store icon, feature graphic, screenshots from all four chapters, support email and release notes. Check that screenshots reflect the shipping UI.
- [ ] Complete Play Console declarations and any required closed test. If the account falls under the newer personal-account rule, plan for at least 12 continuously opted-in testers for 14 days and apply for production access. Recheck [testing eligibility](https://support.google.com/googleplay/android-developer/answer/14151465) and [target API requirements](https://support.google.com/googleplay/android-developer/answer/11926878) before submission.
- [ ] **Release decision** — Record the tested version, remaining issues, owner approval and support contact. Hold for unsigned builds, unresolved policy issues, reproducible crashes, progress loss or blocked progression. Document accepted lower-priority issues in [TODO.md](TODO.md).
- [ ] Submit the approved candidate. Check Android vitals, reviews, support reports and ad behavior if applicable after launch, again after 24 hours and at one week. For a serious regression, pause distribution where available and prepare a verified fix with a higher version code.
