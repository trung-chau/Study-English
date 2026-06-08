# Review Code Workflow

Use this workflow when reviewing code after changes. This skill must work independently: do not assume the reviewer remembers earlier implementation context.

## Review Goal

Find bugs, regressions, architecture violations, missing verification, and maintainability risks introduced by the current changes. Prioritize actionable issues over style comments.

## Required Context

1. Read root `AGENTS.md`.
2. Read any relevant module-level `AGENTS.md` files for changed paths.
3. Read relevant rules in `.codex/rules/`.
4. Inspect the current branch and changed files.

Suggested commands:

```bash
git branch --show-current
git status --short
git diff --stat
git diff -- <path>
git diff --cached -- <path>
git ls-files --others --exclude-standard
```

If the repo has untracked files, include them in the review only when they are part of the requested change.

## Review Scope

Check for:

- Build or compile failures.
- Incorrect dependency direction between modules.
- Domain layer depending on Android or implementation details.
- Feature modules depending directly on data implementation modules.
- Hilt bindings placed in the wrong layer.
- Dependencies added outside `gradle/libs.versions.toml`.
- KAPT usage instead of KSP.
- XML layouts added for new UI.
- Product-specific business logic added to the base source without request.
- Placeholder code that is too specific or hard to replace.
- Missing build verification for Gradle/module changes.
- Missing ktlint verification for Kotlin, Gradle Kotlin script, or formatting-sensitive changes.
- Generated files, build outputs, secrets, or IDE-only noise included in source changes.

## Android Base Source Checks

- `domain` must remain pure Kotlin/JVM.
- `data` implements repositories and owns DTOs, DAOs, Room entities, and data Hilt bindings.
- `feature` owns Compose UI, UI state, and ViewModels.
- `core` owns shared infrastructure and reusable UI foundations.
- `build-logic` owns convention plugins and shared Gradle setup.
- New dependencies should use version catalog aliases.
- Kotlin and Gradle Kotlin script changes must pass ktlint.
- Build-impacting changes should be verified with `./gradlew assembleDebug`.

## Verification

Run verification when practical:

```bash
./gradlew ktlintCheckAll
./gradlew projects
./gradlew assembleDebug
```

`./gradlew ktlintCheckAll` is required for every review when the repository provides the task. Treat a ktlint failure as a blocking finding because commits must pass ktlint. Use `./gradlew projects` for module/settings/convention plugin changes. Use `./gradlew assembleDebug` for source, dependency, Hilt, KSP, Room, Compose, or manifest changes.

If verification cannot be run, report why. If `ktlintCheckAll` is missing or cannot run, report it separately in the verification section.

## Review Output Format

Lead with findings. Order findings by severity.

For each finding, include:

- Severity: `P0`, `P1`, `P2`, or `P3`.
- File and line reference when possible.
- Concrete problem.
- Why it matters.
- Suggested fix.

Use this structure:

```text
Findings

- [P1] Title
  File: path/to/file.kt:42
  Problem: ...
  Impact: ...
  Fix: ...

Open Questions

- ...

Verification

- Ran: ...
- Not run: ...
- Ktlint: pass/fail/not run, with reason.
```

If there are no findings, say clearly:

```text
No findings.
```

Then mention any residual risk or tests that were not run.

## Severity Guide

- `P0`: breaks build, data loss, security issue, or app cannot start.
- `P1`: likely runtime crash, wrong architecture dependency, broken DI, or major regression.
- `P2`: maintainability issue, missing verification, incomplete base-source pattern, or moderate behavior risk.
- `P3`: minor cleanup, naming, documentation, or low-risk consistency issue.

## Review Discipline

- Do not rewrite code during review unless explicitly asked.
- Do not report unrelated pre-existing issues unless they are made worse by the current change.
- Do not focus on formatting unless it can cause confusion or tooling failures.
- Prefer fewer high-signal findings over broad commentary.
- If a file is IDE-owned, mention it only if it affects source control hygiene or build behavior.
