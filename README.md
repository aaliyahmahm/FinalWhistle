# Final Whistle: Penalty Shootout
Native Java Android game. Five shots; three goals to win. Keeper picks randomly. Secret name: GoldenBoot. Personal best persists locally.

## Setup
Create an Android Studio **Empty Views Activity** project (Java, package `com.example.finalwhistle`, minimum SDK 23). Close the project. Replace its `app/src/main` directory with this archive's `app/src/main` directory. Keep the generated Gradle wrapper and build configuration (ensure namespace and applicationId match). Reopen, sync, and run. Alternatively copy the archive's root Gradle files into the generated project if using Gradle 8.9 / AGP 8.7.3 and SDK 35. No external libraries required.

## Challenges
1 restart; 2 saved instance state; 3 results activity and intent extras; 4 outcomes array; 5 player name; 6 GoldenBoot; 7 toolbar; 8 ACTION_SEND; 12 custom onDraw; 13 pitch shapes; 14 ball animation; 15 AnimatorSet; 17 icon; 18 dynamic scoreboard.

## Test checklist
- Five shots end the game; 3+ goals win, otherwise lose.
- GoldenBoot guarantees five goals; normal names use random keeper.
- Rotate after two shots and during a shot: score/history remain, in-flight animation settles.
- Restart during animation and after game; no extra shots after five.
- Results shows correct name, goals and best; share opens chooser; Play again resets.
- Close/reopen: best persists. Check small screen scrolling and landscape.

Build and device tests must be performed in Android Studio; not executed in the generation environment.
