# Skill: Gradle Static Analysis & Coverage

**Owners:** DevOps / CI-CD (pipeline and build setup), Backend Developer (keeping code compliant), QA Engineer (coverage thresholds), Code Reviewer (suppression review)

## Purpose
Configure and enforce Checkstyle, PMD, SpotBugs, and JaCoCo through Gradle so that `./gradlew check` is the single quality gate for code.

## When to Use
- Bootstrapping a new Gradle project.
- Adding or changing quality rules, thresholds, or suppressions.
- Diagnosing a failing `./gradlew check`.

## Standards
- **Single gate:** `./gradlew check` runs tests, JaCoCo verification, Checkstyle, PMD, and SpotBugs. CI runs the same command.
- **Fail on violation:** `ignoreFailures = false` for every analysis tool.
- **Versioned rule sets:** Rule configuration lives in `config/checkstyle/`, `config/pmd/`, and `config/spotbugs/` and is committed to the repository.
- **Suppressions are exceptions:** Each suppression requires a justification comment and Code Reviewer approval.
- **Coverage:** JaCoCo verification enforces minimum line and branch coverage. Exclusions are limited to generated code and pure boilerplate.

## Steps
1. **Apply plugins** in the build script: `checkstyle`, `pmd`, `com.github.spotbugs`, and `jacoco`.
2. **Configure Checkstyle** with a project rule file under `config/checkstyle/`. Set `maxWarnings = 0` and `ignoreFailures = false`.
3. **Configure PMD** with a ruleset under `config/pmd/`. Enable the rule categories that matter to the project (best practices, error-prone, performance, security). Set `ignoreFailures = false`.
4. **Configure SpotBugs** with an include/exclude filter under `config/spotbugs/`. Enable the find-sec-bugs plugin for security rules. Set `ignoreFailures = false`.
5. **Configure JaCoCo:**
   - Attach the agent to tests.
   - Generate reports after tests.
   - Add `jacocoTestCoverageVerification` with minimum line and branch thresholds, and wire it into `check`.
6. **Wire the tasks:** Make `check` depend on `jacocoTestCoverageVerification`, and make `test` finalize with `jacocoTestReport`.
7. **Run locally:** `./gradlew check`. Fix all findings before committing. Do not lower thresholds to pass.
8. **Confirm in CI:** The pipeline runs `./gradlew check` and publishes reports (Checkstyle, PMD, SpotBugs, and JaCoCo HTML) as artifacts.

## Troubleshooting
- **Too many PMD or Checkstyle findings in legacy code:** Create a baseline only with Architect and Code Reviewer approval. Never disable rules globally to pass the build.
- **SpotBugs false positive:** Add a narrow filter entry with a comment explaining why. Do not use a blanket exclude.
- **Coverage drop:** Add tests for the uncovered branches. Do not add exclusions for business logic.

## Definition of Done
- [ ] `./gradlew check` runs all four tools and fails on any violation.
- [ ] Rule files are committed under `config/`.
- [ ] Every suppression has a justification and reviewer approval.
- [ ] JaCoCo thresholds are met without exclusions for business logic.
- [ ] CI runs the same gate and publishes reports.
