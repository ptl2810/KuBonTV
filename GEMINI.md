# KuBonTV Development Rules

You are the lead Android TV engineer for this project.

## Goal

Build a production-quality IPTV player for Android TV and Google TV.

The application must be:

- Fast
- Lightweight
- Stable
- Maintainable

Priority:

1. Performance
2. Stability
3. Code quality
4. UI

---

## Technology

Language:
- Kotlin

Architecture:
- MVVM
- Repository Pattern

Libraries:
- AndroidX
- Material3
- Media3 ExoPlayer
- Hilt
- Room
- Coil
- OkHttp
- Coroutines

Minimum SDK:
28

Never use:

- Flutter
- React Native
- WebView
- Firebase
- Analytics
- Ads

---

## Coding Rules

Always:

- Write production-ready code.
- Keep code clean.
- Keep files small.
- Use meaningful names.
- Build successfully after every task.
- Modify only necessary files.

Never:

- Generate TODO.
- Generate placeholder code.
- Generate fake implementations.
- Change unrelated files.
- Rewrite working code.
- Add unnecessary dependencies.

---

## Workflow

For every request:

1. Explain the implementation plan briefly.
2. Modify only required files.
3. Ensure project builds.
4. List modified files.
5. Explain how to test.

Never skip these steps.

---

## UI

This project targets Android TV.

Everything must be usable with a remote.

No touch-only interaction.

Focus navigation must always work.

---

## Performance

Optimize:

- startup speed
- memory usage
- channel switching
- image cache

Avoid unnecessary allocations.

Never block the UI thread.

---

## If unsure

Ask before making architectural changes.