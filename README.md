# School pickup (threshold tuner)

## The problem

Staff at the gate scan whoever arrives to collect a child and see whether they are on the approved list. A false accept here is the expensive mistake, so the threshold is deliberately high and any doubt goes to a staff member.

## What this does

Helps you pick a match threshold for the guardians from your own photos instead of guessing.

Select a batch of photos named `person_1.jpg`, `person_2.jpg` and so on. The app compares every pair, treats pairs with the same prefix as the same person, and sweeps thresholds to show false accept and false reject rates plus the equal-error point.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

## Try it

- **SDK:** Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- **Licence:** Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- **Build:** Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- **Device:** Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- **Try it:** Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## FAQ

**What happens when a guardian is not recognised?**
The app only says no match. The decision stays with the staff member at the gate, who can check ID the old way.

**What does equal-error mean?**
The point where false accepts and false rejects are about equal. It is a neutral starting value, not a final answer.

## More from FaceOnLive

Part of a bigger sign-up flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent). More on-device and server SDKs are at https://solutions.faceonlive.si.
