# Android Studio on Steroids

Copilot, Claude Code & Firebender demo project.

## Quick Start

1. Sync Gradle (🐘 icon)
2. Build (⌘+F9)
3. Should see BUILD SUCCESSFUL

## The Tools

**Copilot** - Fast autocomplete. GPT-5.1 for speed, Claude for logic.  
**Firebender** - Reads Logcat and knows Android. Right-click errors to fix.  
**Claude Code** - Plans first, then codes. Multi-file refactoring.

## Demos

### Demo A: Copilot

File: `feature-logic-gap/.../CalculationEngine.kt`

- Delete TODOs
- Type: `// Calculate tax based on region (DE=19%, US=variable)`
- Watch it autocomplete

### Demo B: Firebender

File: `feature-broken-ui/.../BrokenScreen.kt`

- Open Split view (preview crashes)
- Right-click error → "Fix with Firebender"

### Demo C: Claude Code

File: `feature-legacy-xml/.../fragment_legacy_profile.xml`

- Run: `claude "Refactor fragment_legacy_profile.xml into Compose. Plan first."`
- Show the plan.md it generates

## Security

Check `firebender.json` and `.aiexclude` - without these, AI reads your secrets.

> "Use AI to run faster, but keep your hands on the wheel."
