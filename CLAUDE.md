## Owner directive: delivery-only testing (2026-12-04)

Pat: "I do not want random tests and I must approve any testing before it begins".
Production, content, tweaks, fixes, edits, commits, pushes, merges and branch organization require no tests. Only an intended deliverable triggers planning of the smallest effective verification scope, and actual owner approval is required before execution. Unchanged features are excluded unless a concrete affected dependency is identified. Reuse applicable evidence. Never run stale expectations, create a permanent test for every fix, or rerun a suite by default. Verify the actual product; repair real defects, not obsolete assertions. After delivery, review tests for demonstrated usefulness and development stage; consolidate duplicates, archive obsolete or dormant tests outside active discovery, and preserve useful tests without automatic execution. Do not permanently delete files. Approval flags acknowledge consent; they do not grant it. This directive overrides conflicting older testing instructions, including delegated work and CI. Do not block production while awaiting test approval. Existing security, signing and feature-continuity requirements remain intact; any test execution requires approval.

## November 20 owner operating directive — connected product delivery

**Before new project work, read [AGENTS.md](AGENTS.md) and [Discovery → Delivery](docs/AGENT_DISCOVERY_TO_DELIVERY_PROTOCOL.md).** Their connected-feature contract covers the real user experience, interface, implementation, model/AI where applicable, and outcome. Prioritize useful integrated product and evidence-grounded use over repetitive component tests; preserve observations and handoffs before context resets. These rules extend rather than discard existing project-specific release, safety and continuity requirements. Apply at the next safe boundary; never interrupt another agent's active worktree.

# Command Library Claude entrypoint

## Non-negotiable feature continuity (owner directive)

**If Pat did not explicitly authorize removing a working capability, it stays.** Existing working features, gameplay rules, card effects, interfaces, workflows, integrations, content, data, settings, accessibility, and tools survive fixes, refactors, rewrites, ports, engine replacements and architecture changes. Do not silently delete, stub, disable, simplify, postpone or leave them behind because a new implementation is cleaner or the task named only one feature. Lack of an explicit preservation list is **not** permission to drop anything.

**Before coding**, identify the actual most recent owner-accepted/installed usable baseline and the current authoritative development/integration branch; verify commit ancestry and inspect existing successful implementations, including playable prototypes, simulators and branches that the new work replaces. Neither `main` nor the newest-looking version number alone establishes the full feature set. For replacements or substantial refactors, account for each relevant existing capability and preserve behavior or explicitly approved improvements; check meaningful parity/regressions against the old working path. Recheck on the final integration head. If preservation and the requested change conflict, retain the old working functionality and seek Pat's explicit ruling on that **specific** loss; continue independent non-destructive work. Do not substitute extra paperwork or indiscriminate test campaigns for actual continuity checks. Apply updated guidance at the next safe work boundary without disrupting active writers.


Command Library is a Magic: The Gathering companion app. Android version 1 is Kotlin for phones, foldables and tablets. Windows is a separate Flutter version 2 after Android v1 is accepted. Sync is later.

Do not maintain a separate Claude execution protocol here. The active cross-model protocol is `CONTINUE.md`, and documentation authority is defined by `docs/gauntlet/DOCUMENTATION_POLICY.md`.

## Start here

For a clean resume:

1. Verify current `main`.
2. Read `coordination/state.json`.
3. Read `coordination/ORCHESTRATOR.json`.
4. Read the task card named by `state.next_task` and only the documents it links.
5. Follow `CONTINUE.md` for lease, ownership, checkpoint and recovery rules.

`coordination/handoffs/CURRENT.md`, `docs/gauntlet/STATE.md`, journal/events and historical GAUNTLET editions are recovery/audit material, not mandatory clean-resume reading.

## Hard invariants

- Pat's recorded rulings in `docs/gauntlet/DECISIONS.md` control conflicts.
- One orchestrator lease-holder at a time. Parallel Claude/other workers require explicit disjoint ownership and locks.
- No production placeholders, fake-success adapters or fabricated build/test/source claims.
- No secrets, API keys or signing material in git or logs.
- Public contract, schema, durability, security and source-license changes receive the review required by the active task.
- Kotlin Android v1 uses the current Kotlin ownership/contracts/registry documents. Old Dart/Flutter v1 instructions are historical.
- Shared coordination/configuration files belong to the orchestrator.
- Preserve other writers' branches and commits. No blind reset, clean, rebase or force-push.

Claude subagent definitions may exist in `.claude/agents/`, but only the orchestrator delegates and every worker remains bounded by the current task/lock. `CLAUDE-PARALLEL.md` is valid only when it explicitly says an assignment is active and that assignment agrees with the live queue/locks.

Use the weakest capable model for routine work and stronger review only where risk/complexity warrants it. No essential handoff information may exist only in chat memory.
