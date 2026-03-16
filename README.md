# Subscription Cost Analyzer

This repository is an end-to-end experiment in prompt-driven Android development with Codex. The source specification lives in `prompt.txt`: a single high-level product and engineering prompt instructs Codex to autonomously design and implement a complete offline-first Android app, including architecture, persistence, navigation, reminders, and settings, without an interactive back-and-forth requirements phase.

The second half of the experiment is verification. After the app was generated, the project used the Android MCP server to drive emulator-based validation from Codex. In practice, that means Codex could discover connected devices, launch the app, dump UI hierarchies, tap exact screen coordinates, capture screenshots, and write reproducible test artifacts from inside the same workflow. This is a useful pattern if you want to evaluate not just whether an LLM can write an Android app from a prompt, but whether it can close the loop by operating the built app and documenting observed behavior.

If you want to reproduce this setup yourself, the basic recipe is:

1. Provide Codex with a sufficiently explicit product-and-stack prompt like `prompt.txt`.
2. Let Codex generate the Android project directly in-repo.
3. Expose an emulator or device through the Android MCP server so Codex can use ADB-backed actions such as device discovery, app launch, shell input, UI dumps, and screenshots.
4. Encode expected behavior as test prompts and have Codex execute them against the running app, producing screenshots plus structured `details.md` and `test.md` artifacts.

The value of this repo is therefore twofold: it is both a concrete sample Android application and a reference workflow for prompt-to-app generation plus agent-driven runtime testing on Android.

Subscription Cost Analyzer is an offline-first Android app for tracking recurring subscriptions, upcoming bills, and annualized spending.

## Features

- Dashboard with monthly spend, yearly spend, active subscription count, top subscriptions, category totals, and upcoming bills
- Subscription list with search, category filtering, sorting, add, edit, and delete flows
- Add/edit form with validation for required name and positive amount
- Upcoming bills screen for renewals due in the next 30 days
- Analytics screen with category totals, top costs, and active vs inactive breakdown
- Settings persisted with DataStore for currency symbol, reminder timing, default categories, and theme placeholder
- Offline Room persistence with WorkManager-based billing reminders

## Architecture

- `data`: Room entities, DAO, repository implementations, and DataStore-backed settings repository
- `domain`: app models and repository contracts
- `ui`: Compose screens, shared UI components, theming, and view models
- `navigation`: Navigation Compose routes and app scaffold
- `di`: Hilt modules for database, repositories, and WorkManager access
- `reminder`: notification channel setup, scheduling, and reminder worker
- `util`: calculation, currency, and date formatting helpers

The app uses Kotlin, Jetpack Compose, MVVM, Room, Hilt, Coroutines, Flow/StateFlow, Navigation Compose, Material 3, WorkManager, and DataStore.

## Build

1. Install Android Studio with Android SDK 34 and Java 17.
2. Run `./gradlew test` for unit tests.
3. Run `./gradlew assembleDebug` to build the app.
4. Open the project in Android Studio and run the `app` configuration on a device or emulator.

## Project Structure

```text
app/src/main/java/com/example/subscriptioncostanalyzer
├── data
├── di
├── domain
├── navigation
├── reminder
├── ui
└── util
```
