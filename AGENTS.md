## Owner directive: delivery-only testing (2026-12-04)

Pat: "I do not want random tests and I must approve any testing before it begins".
Production, content, tweaks, fixes, edits, commits, pushes, merges and branch organization require no tests. Only a real requested deliverable can justify the smallest effective verification scope, with actual Pat approval before execution. A commit, checkpoint or PR is not a deliverable. Approval flags acknowledge existing consent; they never grant consent. Unchanged features and dormant work are excluded. Reuse applicable evidence, fix actual defects rather than stale assertions, and archive obsolete or redundant tests without deleting history. No automatic test execution or permanent regression-test requirement. Production continues while approval is pending. This directive controls conflicting older instructions, including delegated work, release recipes and CI; preserve signing, security and product capabilities.

## Owner directive — connected feature delivery and real-use learning (2026-11-20)

**MANDATORY for all agents, subagents and reviewers at the next safe work boundary:** Read [the full Discovery → Delivery protocol](docs/AGENT_DISCOVERY_TO_DELIVERY_PROTOCOL.md) before new implementation. It extends the November 16 rapid-prototype and stop-excessive-testing directives. A feature is not done until authoritative intent, its actual implementation/state, accessible user choice/timing, AI or automation where relevant, and the visible result agree in the real user journey. Change one layer → inspect and integrate affected others. Build first, experience the real artifact, learn and capture evidence, then use proportional end-to-end checks. Do not spend the project budget repeatedly certifying isolated parts instead of completing the product. Prototype broadly and visibly to discover genuine modules; refactor or rewrite based on observed behavior while preserving accepted capabilities. Record direct observations separately from later reconstruction and speculation before context reset. Apply the protocol to the current domain, respect existing release/security gates, owner authority, no-deletion rules and active worktrees. The [full conversation extraction and provenance audit](https://github.com/pemunson90-cmd/PNB2026/blob/policy/discovery-delivery-cross-project-20261120/docs/AGENT_WORKFLOW_CONVERSATION_ANALYSIS_20261120.md) retains the reasoning; do not flatten it to 'tests bad'.

**Project-specific application:** For Command Library, follow actual card data/source → app state → usable Android interaction → accurate view/navigation/storage. Do not substitute mock screens or Kotlin unit proofs for a usable app.

## Owner directive — rapid prototyping, definition of done, and testing priority (2026-11-16)

**This directive applies to every agent, subagent, orchestrator, and reviewer. It takes precedence over older repository instructions requiring test-first development, routine exhaustive verification, perpetual testing, or test-count-based completion. Preserve existing capabilities and do not bypass concrete release/security requirements, but do not invent testing gates.**

**Rapid prototyping is Pat's preferred working method.** Prioritize building and completing a tangible, useful, owner-evaluable product over process, scaffolding, speculative infrastructure, paperwork, or validation for its own sake. A working prototype that delivers the requested experience is more valuable than a thoroughly tested fragment of an unfinished product.

**Before doing any task work, ask Pat what counts as finished for that task.** Establish the actual product-level acceptance target in Pat's terms before implementation, review campaigns, or planning machinery. Do not substitute an agent's assumptions, a test suite, a PR, or a milestone for Pat's definition of done. Once answered, carry out the agreed work without repeatedly reopening the same question; ask again when a genuinely new task lacks a definition or scope materially changes.

**Excessive testing is considered a failure, not a safety goal.** Product completion is more important than testing. Testing comes after there is a product worth testing; it is not an obligation to prove that every action an agent takes is functional. Do not default to test-driven development, per-edit tests, repetitive regressions, broad simulation campaigns, extra reviewers, or CI loops. Make the product first, then run the smallest proportionate checks necessary to resolve concrete risks and enable delivery. Stop checking when those questions are answered, and return to product work. Required high-consequence checks at a real release or integration boundary remain applicable, but must be tightly scoped and must never become an excuse to substitute verification activity for product progress.

**Report completion in product terms:** what is actually usable, what remains unfinished against Pat's definition, and only the verification that materially supports that assessment. A green test suite alone never means the product is finished.

# Command Library agent entrypoint

## Non-negotiable feature continuity (owner directive)

**If Pat did not explicitly authorize removing a working capability, it stays.** Existing working features, gameplay rules, card effects, interfaces, workflows, integrations, content, data, settings, accessibility, and tools survive fixes, refactors, rewrites, ports, engine replacements and architecture changes. Do not silently delete, stub, disable, simplify, postpone or leave them behind because a new implementation is cleaner or the task named only one feature. Lack of an explicit preservation list is **not** permission to drop anything.

**Before coding**, identify the actual most recent owner-accepted/installed usable baseline and the current authoritative development/integration branch; verify commit ancestry and inspect existing successful implementations, including playable prototypes, simulators and branches that the new work replaces. Neither `main` nor the newest-looking version number alone establishes the full feature set. For replacements or substantial refactors, account for each relevant existing capability and preserve behavior or explicitly approved improvements; check meaningful parity/regressions against the old working path. Recheck on the final integration head. If preservation and the requested change conflict, retain the old working functionality and seek Pat's explicit ruling on that **specific** loss; continue independent non-destructive work. Do not substitute extra paperwork or indiscriminate test campaigns for actual continuity checks. Apply updated guidance at the next safe work boundary without disrupting active writers.


## Main integration routing

This main checkout contains the accepted frozen foundation. Active development, state, lease and component assignments live on `agent/cx-thread-recovery-20261013`. Fetch that branch and read its entrypoint and live coordination before any write or assignment. This main routing snapshot and historical locks are not a takeover invitation; root retains exclusive active development and final merge authority. Newer recovery product work is not yet integrated, and Android v1 is incomplete.

Android version 1 is Kotlin. Windows is a separate Flutter version 2 after Android v1 is accepted. Sync is later, after both offline apps run and explicit authorization is recorded.

Do not maintain a separate Codex protocol here. The active cross-model protocol is `CONTINUE.md`, and documentation authority is defined by `docs/gauntlet/DOCUMENTATION_POLICY.md`.

## Start here

For a clean resume:

1. Verify current `main`.
2. Read `coordination/state.json`.
3. Read `coordination/ORCHESTRATOR.json`.
4. Read the task card named by `state.next_task` and only the documents it links.
5. Follow `CONTINUE.md` for lease, ownership, checkpoint and recovery rules.

Use `coordination/handoffs/CURRENT.md`, `docs/gauntlet/STATE.md`, journal/events and historical GAUNTLET editions only when recovery, mismatch investigation or provenance requires them.

## Hard invariants

- Pat's recorded rulings in `docs/gauntlet/DECISIONS.md` control conflicts.
- One orchestrator lease-holder at a time; component writers require explicit disjoint locks/ownership.
- No production placeholders, fake-success adapters or fabricated build/test/source claims.
- No secrets, API keys or signing material in git or logs.
- Public contract, schema, durability, security and source-license changes receive the review required by the active task.
- Kotlin Android v1 uses the current Kotlin ownership/contracts/registry documents. Old Dart/Flutter v1 instructions are historical.
- Shared coordination/configuration files belong to the orchestrator.
- Preserve other writers' branches and commits. No blind reset, clean, rebase or force-push.

Use the weakest capable model for routine work and stronger review only where risk/complexity warrants it. No essential handoff information may exist only in chat memory.


## Dependency selection and version checks

- Before choosing a library or changing version-sensitive code, read the project's manifest and lockfile. Check the exact API and the current stable release against official docs, release notes, and migration guides. Record the resolved version, source links, and any relevant device or runtime constraint in the handoff.
- Use the newest compatible stable release by default. If the current pin is older, favor moving forward; name the specific blocker if staying back. Keep version changes explicit in the manifest and lockfile and report what changed. Do not fold a dependency migration into an unrelated change.
- Look at beta or preview versions when they offer a concrete feature or fix worth trying. Keep the experiment on an isolated branch or build and keep the working stable baseline available. Record the benefit, risks, and rollback path before proposing adoption.
- This rule does not authorize installs, upgrades, tests, builds, commits, pushes, or changes outside the approved task.
