# Sydra for JetBrains IDEs & Android Studio

Three plugins, same versions and features as the VS Code / Open VSX releases,
made JetBrains-compatible (IntelliJ Platform, `com.intellij.modules.platform`
only — no IntelliJ-IDEA-only dependencies, so they install in Android Studio too):

| Plugin | Version | What it does |
|---|---|---|
| **Sydra Themes** | 1.0.6 | All 50 themes (34 dark, 16 light), Sydra Dark Cute default, Tools → Sydra Themes → Next / Previous / Toggle Dark-Light |
| **Sydra Language Support** | 1.0.6 | `.syd` highlighting, completion, hover docs, live templates, brace matching, commenting, Run / Safe / Auto / Compile / Format actions, executable-path setting |
| **Sydra Care** | 1.0.2 | Eye rest (20 min), water (45 min), focus (25 min) reminders — custom minutes, chime, voice reminder, tool window, pause/resume/reset |

Author: **Md. Sajedur Rahman** (researchersajid) · https://sydra-lang.vercel.app

## Build order

Themes first, then Language, then Care (Sajid's order):

```bash
export JAVA_HOME=/path/to/jdk-21
./gradlew :themes:buildPlugin
./gradlew :language:buildPlugin
./gradlew :care:buildPlugin
```

Plugin zips land in `<module>/build/distributions/`.

> Note (2026-12-28): on the assistant VM, Gradle's daemon could not talk over
> 127.0.0.1 (Java localhost sockets reset there), so the shipped zips were
> also built with `tools/manual-build.sh`, which compiles the same sources
> with `javac` against the IntelliJ Platform 2024.2.5 jars and packages the
> standard plugin zip layout. Same sources, same plugin.xml.

## Install locally (test in Android Studio)

Settings → Plugins → ⚙ → **Install Plugin from Disk…** → choose the zip →
restart. Themes then appear in Settings → Appearance → Theme.

## Publish

See `MARKETPLACE_UPLOAD_BN.md`. Nothing is published without Sajid's
approval and his own JetBrains Marketplace account login.
