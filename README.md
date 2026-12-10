# AI Engineering

A tool-agnostic framework for AI-assisted software engineering. It defines a team of specialist agents, reusable skills, and end-to-end workflows in plain Markdown, so the same definitions work across Cursor, Claude Code, OpenAI Codex, and other AI coding tools.

Backend defaults target Java, Spring Boot, and Gradle. Other roles and workflows are stack-agnostic.

## Structure

```
ai-engineering/
├── AGENTS.md              # Entry point: project context, roster, skills, workflows, baseline standards
├── agents/                # Specialist role definitions
├── skills/
│   └── backend/           # Step-by-step procedures for backend tasks
├── workflows/             # End-to-end collaboration (feature, bug fix, release)
└── adapters/              # Thin bridges to individual AI tools
    ├── cursor/
    ├── claude/
    └── openai/
```

## Application Scaffold

This repository is also a runnable Spring Boot starter (Java 21, Spring Boot 4.2, Gradle 9.9.3).

```bash
./gradlew check     # Spotless, Error Prone, NullAway, ArchUnit, tests, JaCoCo coverage
./gradlew pitest    # mutation testing
./gradlew bootRun   # starts on http://localhost:8080
```

| Endpoint | Purpose | Profile |
| --- | --- | --- |
| `/actuator/health` | Health (liveness and readiness probes) | Always |
| `/v1/greetings/{name}` | Sample feature endpoint | Always |
| `/v3/api-docs` | OpenAPI 3.1 document | `dev` only |
| `/swagger-ui.html` | Swagger UI | `dev` only |
| `/actuator/prometheus` | Metrics | `dev` only |

`./gradlew bootRun` uses the `dev` profile. A deployed jar runs without it, so the developer endpoints are hidden.

| Path | Contents |
| --- | --- |
| `build.gradle`, `settings.gradle`, `gradle.properties` | Build, dependencies, and quality gates (Spotless, Error Prone, NullAway, ArchUnit, JaCoCo, Pitest) |
| `src/main/` | Application code and `application.yml` |
| `src/test/` | Unit, integration, and ArchUnit architecture tests |

## Core Concepts

| Folder | Holds | Answers the question |
| --- | --- | --- |
| `agents/` | Role definitions: responsibilities, standards, boundaries, handoffs | *Who* does the work? |
| `skills/` | Repeatable procedures with steps and a definition of done | *How* is a task done? |
| `workflows/` | Multi-role flows with stage gates and handoff artifacts | *When* does each role act? |
| `adapters/` | Tool-specific files that point to the core | *Where* does each tool read it? |

## Agents

| Role | File |
| --- | --- |
| Business Analyst | `agents/business-analyst.md` |
| Architect | `agents/architect.md` |
| API Designer | `agents/api-designer.md` |
| Backend Developer | `agents/backend-developer.md` |
| Frontend Developer | `agents/frontend-developer.md` *(placeholder)* |
| QA Engineer | `agents/qa-engineer.md` |
| Security Reviewer | `agents/security-reviewer.md` |
| Code Reviewer | `agents/code-reviewer.md` |
| DevOps / CI-CD | `agents/devops-cicd.md` |
| Upgrade & Modernization Advisor | `agents/upgrade-advisor.md` |

## Skills (Backend)

| Skill | File |
| --- | --- |
| Resilience Patterns | `skills/backend/resilience-patterns.md` |
| Observability Setup | `skills/backend/observability-setup.md` |
| Gradle Static Analysis & Coverage | `skills/backend/gradle-static-analysis.md` |
| OpenAPI 3.1 Documentation | `skills/backend/openapi-documentation.md` |
| Spring Boot Testing | `skills/backend/spring-boot-testing.md` |

## Workflows

| Workflow | File |
| --- | --- |
| Feature Development (SDD / ODD) | `workflows/feature-development.md` |
| Bug Fixing | `workflows/bug-fixing.md` |
| Release Management | `workflows/release-management.md` |

## Using the Framework

### With Cursor
```bash
mkdir -p .cursor/rules && cp adapters/cursor/rules/*.mdc .cursor/rules/
```

### With Claude Code
```bash
cp adapters/claude/CLAUDE.md CLAUDE.md
```
Keep `AGENTS.md` at the same level so the `@AGENTS.md` import resolves.

### With OpenAI Codex
Codex reads `AGENTS.md` from the repository root automatically. No setup is needed.

## Adding Content

- **New agent:** Create `agents/<role>.md` following the existing sections (Role & Mission, Responsibilities, Standards, Deliverables, Boundaries, Collaboration, Quality Checklist). Add it to the roster in `AGENTS.md`.
- **New skill:** Create `skills/<area>/<task>.md` with Purpose, When to Use, Steps, and Definition of Done. Add it to the skills table in `AGENTS.md`.
- **New workflow:** Create `workflows/<flow>.md` with stages, gates, and a handoff table. Add it to the workflows table in `AGENTS.md`.
- **New tool:** Create `adapters/<tool>/` with a thin file that points to `AGENTS.md` and the core folders. Add it to `adapters/README.md`.

## Principles

- **Core stays neutral.** Definitions in `AGENTS.md`, `agents/`, `skills/`, and `workflows/` never depend on a specific tool.
- **Adapters stay thin.** They point to the core and never copy its content.
- **Quality gates are not optional.** Do not suppress or weaken checks to make a build pass.
- **No secrets in the repository.** Use environment-specific configuration outside version control.
