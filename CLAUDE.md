## Owner directive: delivery-only testing (2026-12-04)

Pat: "I do not want random tests and I must approve any testing before it begins".
Production, content, tweaks, fixes, edits, commits, pushes, merges and branch organization require no tests. Only a real requested deliverable can justify the smallest effective verification scope, with actual Pat approval before execution. A commit, checkpoint or PR is not a deliverable. Approval flags acknowledge existing consent; they never grant consent. Unchanged features and dormant work are excluded. Reuse applicable evidence, fix actual defects rather than stale assertions, and archive obsolete or redundant tests without deleting history. No automatic test execution or permanent regression-test requirement. Production continues while approval is pending. This directive controls conflicting older instructions, including delegated work, release recipes and CI; preserve signing, security and product capabilities.

# Command Library Claude entrypoint

## MANDATORY: update stale docs after every PR/push

**Standing order from Pat: every PR and every push must leave current documentation accurate.** After opening, updating or merging a PR, and after every push, review the affected docs against the actual code and repository state. Update stale or outdated instructions, status, versions, paths, commands, links and handoffs before calling the work finished. Include known corrections with the change when possible; verify them again after publication. Do not make empty edits when the docs are already current.

- **Agentic work:** use the smallest capable model available for the documentation pass. Escalate only when the task needs it.
- **Regular chat or bots without model selection:** do the documentation work with the available model. Lack of model selection is not a reason to skip it.
- Update the existing authoritative document and its affected pointers. Preserve historical evidence as history; avoid creating competing status documents.
- End the PR/push closeout with the docs updated, or what was checked and why no update was needed. If blocked, name the stale file/claim, blocker and next action; do not claim the docs are current.
- Respect existing file ownership, approval and publication rules. Pass changes through the current coordinator at a safe boundary; preserve active work. This order does not authorize an otherwise unapproved push, merge, deletion, deployment or spending.
- Keep checks proportional to documentation changes. Do not start broad application suites or automatic push/CI loops just for this order. A docs-only follow-up still gets a freshness check; do not keep committing solely to update the follow-up's own commit identifier.

## Non-negotiable feature continuity (owner directive)

**If Pat did not explicitly authorize removing a working capability, it stays.** Existing working features, gameplay rules, card effects, interfaces, workflows, integrations, content, data, settings, accessibility, and tools survive fixes, refactors, rewrites, ports, engine replacements and architecture changes. Do not silently delete, stub, disable, simplify, postpone or leave them behind because a new implementation is cleaner or the task named only one feature. Lack of an explicit preservation list is **not** permission to drop anything.

**Before coding**, identify the actual most recent owner-accepted/installed usable baseline and the current authoritative development/integration branch; verify commit ancestry and inspect existing successful implementations, including playable prototypes, simulators and branches that the new work replaces. Neither `main` nor the newest-looking version number alone establishes the full feature set. For replacements or substantial refactors, account for each relevant existing capability and preserve behavior or explicitly approved improvements; check meaningful parity/regressions against the old working path. Recheck on the final integration head. If preservation and the requested change conflict, retain the old working functionality and seek Pat's explicit ruling on that **specific** loss; continue independent non-destructive work. Do not substitute extra paperwork or indiscriminate test campaigns for actual continuity checks. Apply updated guidance at the next safe work boundary without disrupting active writers.


Command Library is a Magic: The Gathering companion app. Android version 1 is Kotlin for phones, foldables and tablets. Windows is a separate Flutter version 2 after Android v1 is accepted. Sync is later.

Do not maintain a separate Claude execution protocol here. The active cross-model protocol is `CONTINUE.md`, and documentation authority is defined by `docs/gauntlet/DOCUMENTATION_POLICY.md`.

## Start here

For a clean resume:

1. Verify current `main` and the continuation branch named by `state.working_branch`; use that branch's live pointers and preserve dirty/unpublished work.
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
