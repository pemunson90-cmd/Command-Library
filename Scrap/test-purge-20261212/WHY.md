# Test purge, 2026-12-12

This folder holds every test, check script and test-only workflow archived under Pat's Dec 9 2026 rule: "all tests must be audited before they are run every time without fail. I want the literal actual bare minimum amount of testing. If there are duplicate tests. If there are redundant tests. If there are tests that are written just to fail to prove something. I want all of those fucking destroyed. They go to the archive with a note as to why they suck." Also applied: the Dec 4 2026 rapid-prototyping rule (only the bare minimum check before a deliverable, that the app launches without crashes) and the no-save-tests rule (the only exception is backing out of a game and resuming it in the same APK).

Nothing was deleted. Every file keeps its original repository path under this folder. This folder is outside the Gradle project (android-app/) and outside .github/workflows, so builds, test discovery and GitHub Actions do not see it.

Base branch: agent/cx-thread-recovery-20261013 at 7fa779b. Earlier archive from the Dec 4 audit: Scrap/testing-20261204/.

## Kept

- android-app/app/src/androidTest/kotlin/com/architectpsg/commandlibrary/AppLaunchTest.kt: the only check that launches the real app (MainActivity, real app graph, Room database, settings) on a device. It is the launch check. It has 4 methods; only realCatalogOpensAndReportsNoCatalogInstalled is a pure launch smoke, the other 3 (search, theme save, rules import) go further. Kept whole; Pat can rule on trimming it.

- No back-out-and-resume check was kept. The nearest candidate, OrdinaryLifeAppIntegrationTest.kt, is a Robolectric host test (not run in the APK) that bundles commander damage, grouped undo, draw/finish/reopen and a cross-epoch persisted resume, and it only compiles together with PlainDeckExportBoundaryIntegrationTest.kt (a deck export test). Restore it from here if Pat wants it as the resume check.

## Archived files

- android-app/data/network/src/androidTest/AndroidManifest.xml: instrumentation manifest used only by archived network device tests
- android-app/app/src/test/resources/robolectric.properties: Robolectric config used only by archived host tests
- android-app/feature/shell/src/test/resources/robolectric.properties: Robolectric config used only by archived host tests
- android-app/feature/decks/src/test/resources/apply-request-v1.hex: fixture used only by archived tests
- android-app/feature/decks/src/test/resources/undo-request-v1.hex: fixture used only by archived tests
- android-app/feature/decks/src/test/resources/patch-rename-v1.hex: fixture used only by archived tests
- android-app/feature/catalog/src/test/resources/hanweir-battlements.json: fixture used only by archived tests
- android-app/feature/catalog/src/test/resources/english-three-printings.json: fixture used only by archived tests
- android-app/feature/catalog/src/androidTest/assets/english-three-printings.json: fixture used only by archived tests
- android-app/data/storage/src/test/resources/rulings-schema6.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/source-receipt-schema7.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/deck-versions-schema14.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/deck-drafts-schema15.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/inventory-schema12.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/search-projection-schema4.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/deck-edits-schema11.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v1-snapshot.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/patch-empty-v1.hex: fixture used only by archived tests
- android-app/data/storage/src/test/resources/search-projection-schema9.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/empty-inventory-patch-v1.hex: fixture used only by archived tests
- android-app/data/storage/src/test/resources/deck-library-schema10.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/search-projection-schema8.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/patch-rename-v1.hex: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-schema5.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/inventory-schema13.sql: fixture used only by archived tests
- android-app/data/storage/src/test/resources/minimal-owned-lot-v1.hex: fixture used only by archived tests
- android-app/feature/decks/src/test/resources/deck-library/create-request-v1.hex: fixture used only by archived tests
- android-app/feature/decks/src/test/resources/deck-library/duplicate-request-v1.hex: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/archive-pick.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/checkpoint.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/README.md: notes for archived life codec golden fixtures
- android-app/data/storage/src/test/resources/life-codec-v2/archive-dice.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/event-dice.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/event-coin.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/event-order.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/event-continue.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/profile.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/archive-order.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/snapshot.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/archive-coin.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/event-pick.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/archive-continue.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/life-codec-v2/creation.bin: fixture used only by archived tests
- android-app/data/storage/src/test/resources/deck-codec/minimal-v1.hex: fixture used only by archived tests
- android-app/data/storage/src/test/resources/decks/draft-request-v1-oracles.json: fixture used only by archived tests
- android-app/data/storage/src/test/resources/decks/draft-v1-oracles.json: fixture used only by archived tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/AnthropicProviderGenerationAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DeckDraftAddAppGraphUiIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/ManualTagsAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/InventoryRoomIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/EnglishCatalogAccessIntegrationTest.kt: duplicate: wrapper that re-runs the same sharedTest cases in another source set
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/AiHistoryAppIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DeckDraftAppGraphUiIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/PlainDeckExportAppGraphUiIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/RealHostDirectoryLinuxTest.kt: test of a test helper (Robolectric host OS shadow)
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/CollectionBulkAppGraphIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DeckStatisticsAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/ProviderProfilesAppIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/CardArtworkAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/ProviderGenerationAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/OfflinePromptAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DeckVersionsRoomIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/PlainDeckExportBoundaryIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/PlainDeckImportAppGraphUiIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/BasicDeckValidationAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/BoardConstraintAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/ProviderProfilesRoomIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/ResponsesProviderGenerationAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DeckDraftRoomIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DrawProbabilityAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/RealHostDirectoryLinux.kt: helper/harness used only by archived tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/AdvancedQueryAppIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/RulingsSourceIntegrationTest.kt: duplicate: wrapper that re-runs the same sharedTest cases in another source set
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DeckSchemaRoomIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/CollectionTextExportAppIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/PlainDeckImportBoundaryIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/RealHostBlockGuardOs.kt: helper/harness used only by archived tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/OrdinaryLifeAppIntegrationTest.kt: nearest back-out/resume candidate, but a Robolectric host test (not the APK) that bundles commander damage, grouped undo, draw/reopen and a cross-epoch persisted resume, and it only compiles with PlainDeckExportBoundaryIntegrationTest.kt (an export test); archived as save/feature test, see note at top
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/PromptOverridesAppIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/DeckMarkOwnedAppGraphUiIntegrationTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/sharedTest/kotlin/com/architectpsg/commandlibrary/EnglishCatalogAccessIntegrationTest.kt: feature integration cases (catalog download / rulings source); also run twice via test/ and androidTest/ wrappers
- android-app/app/src/sharedTest/kotlin/com/architectpsg/commandlibrary/RulingsSourceIntegrationTest.kt: feature integration cases (catalog download / rulings source); also run twice via test/ and androidTest/ wrappers
- android-app/app/src/sharedTest/kotlin/com/architectpsg/commandlibrary/ProfilesAppGraphIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/sharedTest/kotlin/com/architectpsg/commandlibrary/ProfileCounterUiIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/app/src/androidTest/kotlin/com/architectpsg/commandlibrary/EnglishCatalogAccessIntegrationTest.kt: duplicate: wrapper that re-runs the same sharedTest cases in another source set
- android-app/app/src/androidTest/kotlin/com/architectpsg/commandlibrary/LifePlatformIntegrationTest.kt: save test (life game persisted through a DB close and reopen), Pat ruled no save tests
- android-app/app/src/androidTest/kotlin/com/architectpsg/commandlibrary/RulingsSourceIntegrationTest.kt: duplicate: wrapper that re-runs the same sharedTest cases in another source set
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/di/LifeSystemSourcesTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/app/src/test/kotlin/com/architectpsg/commandlibrary/di/AppCardArtworkAccessTest.kt: feature integration test (Robolectric host app graph), not a launch check
- android-app/feature/collection/src/test/kotlin/com/architectpsg/commandlibrary/feature/collection/PlainCollectionTextExporterTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/collection/src/test/kotlin/com/architectpsg/commandlibrary/feature/collection/InventoryProjectionPropertyTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/collection/src/test/kotlin/com/architectpsg/commandlibrary/feature/collection/InventoryPatchReducerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/collection/src/test/kotlin/com/architectpsg/commandlibrary/feature/collection/InventoryProjectionContractCases.kt: unit/feature/rule test, not a launch check
- android-app/feature/search/src/test/kotlin/com/architectpsg/commandlibrary/feature/search/QueryParserBoundsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/search/src/test/kotlin/com/architectpsg/commandlibrary/feature/search/CatalogQuerySqlOracleTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/search/src/test/kotlin/com/architectpsg/commandlibrary/feature/search/LocalCardQueryParserTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/search/src/test/kotlin/com/architectpsg/commandlibrary/feature/search/CatalogQueryCompilerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/search/src/test/kotlin/com/architectpsg/commandlibrary/feature/search/SearchNumericComparisonTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/ExternalizedStringsTest.kt: string-resource lint style test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/DraftBackgroundObserverTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/rules/src/androidTest/kotlin/com/architectpsg/commandlibrary/feature/rules/LocalRulesInstrumentedTest.kt: feature device test, not a launch check
- android-app/feature/validation/src/test/kotlin/com/architectpsg/commandlibrary/feature/validation/LocalBoardConstraintChecksTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/CommandLibraryShellTest.kt: shell composable with fake ports; duplicate of the launch coverage AppLaunchTest gives on the real app
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/CollectionUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/ProfilesUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/NameSuggestionsUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/KeywordRulesFixture.kt: helper/harness used only by archived tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/OracleTextFixture.kt: helper/harness used only by archived tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/ProfilesCounterUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/DownloadsUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/DeckEditorUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/DownloadsFixture.kt: helper/harness used only by archived tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/SyntheticPorts.kt: helper/harness used only by archived tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/RulingsUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/ProfileCommanderUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/PrintingSelectionUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/DeckLibraryUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/DeckVersionsUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/OracleTextUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/CardKeywordUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/ShellUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/ShellUiHarness.kt: helper/harness used only by archived tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/RulingsFixture.kt: helper/harness used only by archived tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/ProfileAppearanceUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/DeckVersionsShellUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/sharedTest/kotlin/com/architectpsg/commandlibrary/feature/shell/CollectionBulkUiTest.kt: feature UI test (Robolectric and device), not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/RulesCursorTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/RulesSqlTestDatabase.kt: helper/harness used only by archived tests
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/RulesCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/KeywordRulesLookupTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/ProviderProfileCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/AnthropicMessagesWireCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/ResponsesWireCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/ChatCompletionsWireCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/DurableProviderGenerationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/HttpsResponsesClientTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/HttpsAnthropicMessagesClientTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/ProviderProfilePolicyTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/OfflinePromptTextTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/LocalOfflineDeckPromptsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/ai/src/test/kotlin/com/architectpsg/commandlibrary/feature/ai/HttpsChatCompletionsClientTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/LocalBasicDeckValidationEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/DeckEntryDiffTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/BasicCommanderChecksTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/ManualDeckTagPlannerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/LocalDeckStatisticsEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/LocalDrawProbabilitiesTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/DeckSnapshotValidatorTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/DeckDocumentDiffTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/DeckPatchReducerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/LocalDeckDraftPlannerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/DeckStatisticsReducerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/settings/src/test/kotlin/com/architectpsg/commandlibrary/feature/settings/SettingsPersistenceBoundsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/settings/src/test/kotlin/com/architectpsg/commandlibrary/feature/settings/DataStoreSettingsRepositoryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/settings/src/test/kotlin/com/architectpsg/commandlibrary/feature/settings/SettingsTestSupport.kt: helper/harness used only by archived tests
- android-app/feature/settings/src/test/kotlin/com/architectpsg/commandlibrary/feature/settings/SettingsStoreCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/ScryfallRulingsMetadataCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/DurableArtifactFilesTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalCatalogDeckFactsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/SourceMetadataCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalPreparedCardQueryTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalRulingsImportTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/RulingsImportFixture.kt: helper/harness used only by archived tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalBulkCatalogTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/CatalogSearchProjectorTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/FullCatalogSourceCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/RulingsSourceReceiptTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/CatalogSearchPreparationStoreTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/BoundedRecordBatchesTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/SearchProjectionSqlDatabase.kt: helper/harness used only by archived tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/CatalogSearchReadinessTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/EnglishSearchPageCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalCatalogRulingsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalCatalogFormatLegalityTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalCatalogSourceVersionTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/CatalogQueryCursorTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/TrustedEnglishSearchProfileTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/SearchVerificationPositionTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/RulingsTrustedInstallationTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalOriginCooldownTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalCatalogSearchPreparationTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/FullCatalogDecodedInputTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/CatalogGenerationCleanupTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/AcquisitionPayloadCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalAcquisitionTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/JsonLinesFramerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/ScryfallCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalCatalogIdentitiesTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/ScryfallRulingRecordCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/JsonArrayFramerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/test/kotlin/com/architectpsg/commandlibrary/feature/catalog/CatalogTextLookupTest.kt: unit/feature/rule test, not a launch check
- android-app/data/network/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/network/AcquisitionWireIntegrationTest.kt: feature device test, not a launch check
- android-app/feature/collection/src/test/kotlin/com/architectpsg/commandlibrary/feature/collection/persistence/InventoryRequestsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/pricing/src/test/kotlin/com/architectpsg/commandlibrary/feature/pricing/OwnedQuantityContractCases.kt: unit/feature/rule test, not a launch check
- android-app/feature/pricing/src/test/kotlin/com/architectpsg/commandlibrary/feature/pricing/QuantityFlowOracleTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/pricing/src/test/kotlin/com/architectpsg/commandlibrary/feature/pricing/LocalOwnedQuantityAllocatorTest.kt: unit/feature/rule test, not a launch check
- android-app/core/common/src/test/kotlin/com/architectpsg/commandlibrary/core/common/ContractSemanticsTest.kt: unit/contract test, not a launch check
- android-app/core/common/src/test/kotlin/com/architectpsg/commandlibrary/core/common/CanonicalCardComparisonTest.kt: unit/contract test, not a launch check
- android-app/core/common/src/test/kotlin/com/architectpsg/commandlibrary/core/common/ConsentCoordinatorTest.kt: unit/contract test, not a launch check
- android-app/core/common/src/test/kotlin/com/architectpsg/commandlibrary/core/common/RollbackOnlyLatchTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/network/src/test/kotlin/com/architectpsg/commandlibrary/data/network/Acquisition429MetadataTest.kt: unit/feature/rule test, not a launch check
- android-app/data/network/src/test/kotlin/com/architectpsg/commandlibrary/data/network/HttpFailureMetadataTest.kt: unit/feature/rule test, not a launch check
- android-app/data/network/src/test/kotlin/com/architectpsg/commandlibrary/data/network/OkHttpNetworkClientTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/catalog/src/androidTest/kotlin/com/architectpsg/commandlibrary/feature/catalog/AndroidCatalogServicesTest.kt: feature device test, not a launch check
- android-app/feature/catalog/src/androidTest/kotlin/com/architectpsg/commandlibrary/feature/catalog/LocalCatalogInstrumentedTest.kt: feature device test, not a launch check
- android-app/feature/catalog/src/androidTest/kotlin/com/architectpsg/commandlibrary/feature/catalog/AndroidCatalogVerifiedInputBindingTest.kt: feature device test, not a launch check
- android-app/feature/catalog/src/androidTest/kotlin/com/architectpsg/commandlibrary/feature/catalog/AndroidArtifactLocatorTest.kt: feature device test, not a launch check
- android-app/feature/links/src/test/kotlin/com/architectpsg/commandlibrary/feature/links/LinkTemplateRendererTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/links/src/test/kotlin/com/architectpsg/commandlibrary/feature/links/LocalCardLinksTest.kt: unit/feature/rule test, not a launch check
- android-app/data/vault/src/test/kotlin/com/architectpsg/commandlibrary/data/vault/VaultEnvelopeTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/vault/src/test/kotlin/com/architectpsg/commandlibrary/data/vault/AndroidSecretVaultTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/vault/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/vault/AndroidSecretVaultInstrumentedTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/transfer/src/test/kotlin/com/architectpsg/commandlibrary/feature/transfer/PlainTextDeckListParserTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/transfer/src/test/kotlin/com/architectpsg/commandlibrary/feature/transfer/PlainTextDeckListRendererTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/parser/RulesParserMutationTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/parser/RulesMultiLetterAuditProbeTest.kt: probe/audit test written to prove a point, not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/parser/SyntheticRules.kt: helper/harness used only by archived tests
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/parser/Utf8LineReaderTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/parser/RulesParserLimitsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/parser/RuleReferenceScannerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/rules/src/test/kotlin/com/architectpsg/commandlibrary/feature/rules/parser/RulesTextParserTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckEditorControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/RetainedDeckDraftEditorRecoveryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ProfilesControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/CollectionTextExportControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/CollectionControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/RulingsControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckDraftQueuedInputTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/PromptOverrideControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/PlainDeckImportControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/BoardConstraintControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/CardArtworkControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ProfileAppearanceControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/PlainDeckExportControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckDraftDialogUiTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/CollectionTextExportAdmissionTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/PrintingSelectionControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/OfflinePromptControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ProviderGenerationControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ShellControllersTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/CollectionBulkControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/AdvancedQueryControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/OrdinaryLifeControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ProviderProfileActionsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ProfilesCounterControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckStatisticsControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckMarkOwnedRecoveryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/AiHistoryControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ConsentReviewControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ManualTagsControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/BasicDeckValidationControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ImportControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ProviderProfilesControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckVersionsControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ControllerScope.kt: helper/harness used only by archived tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/SettingsControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckLibraryControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/ProfileCommanderControllerTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/RetainedDeckDraftEditorTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckMarkOwnedUiTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DownloadsControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/SearchControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/InventoryMutationGateTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/PlainDeckExportUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/RulingsDownloadsControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DeckMarkOwnedControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/DrawProbabilityControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/PlainDeckImportUiTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/presentation/RulesControllerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/document/PlainDeckInputSourceTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/document/PlainDeckDocumentWriterTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/document/DocumentChunkStreamTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/test/kotlin/com/architectpsg/commandlibrary/feature/shell/document/ContentResolverDocumentSourceTest.kt: unit/feature/rule test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/HttpHeaderTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/CatalogSearchPreparationContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/ValuesTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/RulingsContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/GameCreationContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/PrintingFaceAssetTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/LifeActionContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/LifeRandomContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/LifePersistenceContractsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/LifeEventContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/VariantShuffleContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/LocalRulesContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/FullCatalogContractsTest.kt: unit/contract test, not a launch check
- android-app/core/model/src/test/kotlin/com/architectpsg/commandlibrary/core/model/LifeStateContractsTest.kt: unit/contract test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/persistence/DeckVersionRequestTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/persistence/DeckEditRequestTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/persistence/DeckDraftFramesTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/persistence/DeckVersionFramingTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/decks/src/test/kotlin/com/architectpsg/commandlibrary/feature/decks/persistence/DeckLibraryRequestsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/shell/src/androidTest/kotlin/com/architectpsg/commandlibrary/feature/shell/ui/VisualSystemAcceptanceTest.kt: UI viewport/theme/scale screenshot matrix
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/NamedParametersTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/StorageLatchTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/SchemaVersionGateTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/sharedTest/kotlin/com/architectpsg/commandlibrary/data/storage/LegacyDdlSnapshot.kt: helper/harness used only by archived tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/AcquisitionStorageMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/FullCatalogMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/PersistedLifeServiceIntegrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/CalendarHistoryCompatibilityTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/RulingsStorageMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/OriginCooldownMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/RulesStorageMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/StorageDatabaseTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/androidTest/kotlin/com/architectpsg/commandlibrary/data/storage/SearchProjectionStorageMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeCounterEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeSemanticUndoTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/CounterReducerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeResultEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/SeatClockReducerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeTimingEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/SnapshotGraphValidatorTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/CalendarGameHistoryFilterTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/SnapshotVariantValidatorTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeFixtures.kt: helper/harness used only by archived tests
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeGameInitializerTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeRandomEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeVariantShuffleTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/RandomToolsTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeTableEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeActionEventEngineTest.kt: unit/feature/rule test, not a launch check
- android-app/feature/life/src/test/kotlin/com/architectpsg/commandlibrary/feature/life/domain/LifeVariantManagerTest.kt: unit/feature/rule test, not a launch check
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/LifeMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/InventoryReservationIndexMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/DeckLibraryMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/SearchProjectionMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/DeckUndoMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/RulingsMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/DeckDraftMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/InventoryMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/DeckNamedVersionMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/LegacyDdlSnapshotTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/schema/CatalogSourceReceiptMigrationTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/ai/AiHistoryPayloadCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/ai/SqlLocalProviderProfilesTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/ai/SqlLocalPromptOverridesTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/ai/SqlLocalAiHistoryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/SqlLocalPersonalTagsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlLifeGameStoreTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/LifeActionContextTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/VariantShuffleStorageTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlPersistedGameServiceTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlLifeGameLifecycleTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlLifeGameHistoryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/HostLifeDatabase.kt: helper/harness used only by archived tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/CustomVariantSessionsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlLifeGameSessionsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/LifeRandomPredecessorTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/LifeMutationFixtures.kt: helper/harness used only by archived tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlLifeEventReaderTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlLifeGameMutatorTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/CalendarHistorySqliteTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlLifeGameCommandsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/LiveCommandHistoryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/SqlPlayerProfileRepositoryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/collection/codec/OwnedLotPayloadCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/collection/codec/LocalInventoryPatchCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/collection/persistence/SqlLocalInventoryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/collection/persistence/LocalInventoryContractCases.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/collection/persistence/InventoryHostDatabase.kt: helper/harness used only by archived tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/codec/LocalDeckPatchCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/codec/DeckPayloadCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/codec/DeckPayloadBoundsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/codec/DeckDraftPayloadCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/HostDeckVersionDatabase.kt: helper/harness used only by archived tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/SqlLocalDeckDraftsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/HostDeckDraftDatabase.kt: helper/harness used only by archived tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/HostDeckDatabase.kt: helper/harness used only by archived tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/SqlLocalDeckVersionsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/SqlLocalDeckDraftsRecoveryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/SqlLocalDeckLibraryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/HostDeckEditDatabase.kt: helper/harness used only by archived tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/decks/persistence/SqlLocalDeckEditsTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/codec/LifePayloadCodecTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests
- android-app/data/storage/src/test/kotlin/com/architectpsg/commandlibrary/data/storage/life/codec/LifeBinaryTest.kt: save test (persistence, migration, codec, schema, profile or transfer), Pat ruled no save tests

## Archived scripts

- scripts/check_continuity.py: coordination/doc pointer consistency checker, not a launch check; only run by the archived continuity and native-focused workflows and as a checkpoint ritual
- scripts/check_kotlin_architecture.py: architecture registry checker, imported only by check_continuity.py
- scripts/verify_kotlin_contracts.py: static contract-presence check, only run by the archived kotlin-contracts workflow
- scripts/kotlin_capability.sh: toolchain self-test (JDK, Gradle, SDK presence), only run by the archived kotlin-capability workflow
- scripts/collect_visual_captures.py: evidence collector for the archived VisualSystemAcceptanceTest screenshot matrix
- scripts/test_visual_captures.py: test of a test tool (collect_visual_captures.py)

## Archived GitHub workflows (test-only)

- .github/workflows/android-native-focused.yml: runs only device tests for data/network, data/storage and data/vault plus the continuity checker
- .github/workflows/artwork-host.yml: runs only scoped artwork unit tests and compiles test APKs
- .github/workflows/continuity.yml: runs only the archived continuity checker
- .github/workflows/k3-catalog-jvm.yml: runs only catalog JVM unit tests
- .github/workflows/k3-rules-jvm.yml: runs only rules JVM unit tests and test evidence collection
- .github/workflows/k3-shell-jvm.yml: runs only shell JVM unit tests
- .github/workflows/kotlin-capability.yml: toolchain self-test only
- .github/workflows/kotlin-contracts.yml: runs only core contract unit tests
- .github/workflows/m2-life-domain-jvm.yml: runs only life domain JVM unit tests

## Config edits that went with the move

- android-app/app/build.gradle.kts: removed the Test-task block that pointed the archived Room upgrade tests at old schema fixtures in data/storage/src/test/resources (those fixtures are archived here; leaving inputs.file on missing files would break any test task). Removed text:

```kotlin
// Reuse independently exported old schema fixtures for actual Room upgrade checks.
tasks.withType<Test>().configureEach {
    val oldDeckSchema = storageProject.file("src/test/resources/search-projection-schema9.sql")
    inputs.file(oldDeckSchema)
    systemProperty("commandlibrary.schema9.fixture", oldDeckSchema.absolutePath)
    val inventoryBase = storageProject.file("src/test/resources/deck-edits-schema11.sql")
    inputs.file(inventoryBase)
    systemProperty("commandlibrary.schema11.fixture", inventoryBase.absolutePath)
    val inventoryPrevious = storageProject.file("src/test/resources/inventory-schema12.sql")
    inputs.file(inventoryPrevious)
    systemProperty("commandlibrary.schema12.fixture", inventoryPrevious.absolutePath)
    val versionsPrevious = storageProject.file("src/test/resources/inventory-schema13.sql")
    inputs.file(versionsPrevious)
    systemProperty("commandlibrary.schema13.fixture", versionsPrevious.absolutePath)
    val draftsPrevious = storageProject.file("src/test/resources/deck-versions-schema14.sql")
    inputs.file(draftsPrevious)
    systemProperty("commandlibrary.schema14.fixture", draftsPrevious.absolutePath)
}
```

- .github/workflows/android-k2.yml (kept, it is the only workflow that builds and retains the APK): removed the step that asserted JVM unit test reports exist (there are none now, so it would fail the build job) and the step that ran the archived collect_visual_captures.py. Removed text:

```yaml
      - name: Count executed JVM tests
        shell: bash
        run: |
          python3 - <<'PY'
          import pathlib, xml.etree.ElementTree as ET
          reports = [p for p in pathlib.Path('android-app').glob('**/build/test-results/**/TEST-*.xml')]
          assert reports, 'No executed JVM test reports'
          total = failures = skipped = 0
          for p in reports:
              r = ET.parse(p).getroot()
              total += int(r.get('tests', 0))
              failures += sum(max(int(r.get(kind + 's', 0)), sum(case.find(kind) is not None for case in r.iter('testcase'))) for kind in ('failure', 'error'))
              skipped += max(int(r.get('skipped', 0)), sum(case.find('skipped') is not None for case in r.iter('testcase')))
          print('JVM test reports:', len(reports), 'tests:', total, 'failures+errors:', failures, 'skipped:', skipped)
          assert total - skipped > 0 and failures == 0 and skipped == 0
          PY
      - name: Collect synthetic visual captures
        if: always() && steps.gate.outputs.run == 'true'
        run: python3 scripts/collect_visual_captures.py --adb "$ANDROID_HOME/platform-tools/adb"
```

- docs/gauntlet/DOCUMENTATION_POLICY.md and coordination/CONTINUATION-ROUTING.md: the instruction to run check_continuity.py and the script unit tests now points here instead.

- docs/verification/TEST_INVENTORY_20261204.md: top section states what is kept and points here.

Historical handoffs, task cards, locks, gate reports and verification evidence that name archived tests were left unchanged as records.
