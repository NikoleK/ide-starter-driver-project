# IDE Starter Driver — File and Code Templates UI Tests

This project was created as part of a UI automation test assignment.

It demonstrates automated UI testing of **Settings → Editor → File and Code Templates** using Kotlin, JUnit 5, JetBrains IDE Starter, and Driver.

The initial project setup is based on the official JetBrains IDE Starter examples and was simplified and adapted for the assignment.

## Technologies

- Kotlin
- JUnit 5
- JetBrains IDE Starter
- JetBrains Driver
- Gradle
- Allure

## Scope

The test suite focuses on the built-in **Class** template and covers three aspects of the feature:

- default UI state;
- editing and reverting changes;
- integration with Java class generation.

## Prerequisites

- Gradle wrapper (included)

IDE Starter downloads the required IntelliJ IDEA build and JDK automatically if they are not already available locally.

## Target IDE version

Tests were implemented and verified against **IntelliJ IDEA Ultimate IU-262.8377.35** (2026.2 EAP), downloaded automatically by IDE Starter (June 2026).

Future EAP builds may require updates to UI locators or expected template content in `SettingsDialogExtensions.kt` and `FileTemplateTestData.kt`.

## Running the tests

Run the complete suite:

```bash
./gradlew test
```

Run a single test:

```bash
./gradlew test --tests "filetemplates.FileAndCodeTemplatesJavaClassTests.builtInClassTemplateOnFilesTabShowsDefaultSettings"
./gradlew test --tests "filetemplates.FileAndCodeTemplatesJavaClassTests.revertChangesDiscardsUnsavedClassTemplateEditorChanges"
./gradlew test --tests "filetemplates.FileAndCodeTemplatesJavaClassTests.newJavaClassIsCreatedFromDefaultClassTemplate"
```

## Test reports

### Gradle

- `build/reports/tests/test/index.html`
- `build/test-results/test/`

### Allure

Generate the report:

```bash
./gradlew test allureReport
```

The report is available at:

```
build/reports/allure-report/allureReport/index.html
```

A sample report generated for this assignment is included in:

```
docs/allure-report-screenshot.png
```

![Allure report](docs/allure-report-screenshot.png)

## Project structure

```text
testSrc/
└── filetemplates/
    ├── FileAndCodeTemplatesJavaClassTests.kt
    ├── helper/
    │   ├── IdeSetup.kt
    │   ├── SettingsDialogExtensions.kt
    │   └── ProjectViewExtensions.kt
    └── data/
        ├── FileTemplateTestData.kt
        └── TestProjects.kt
docs/
└── allure-report-screenshot.png
```

## Test scenarios

### `builtInClassTemplateOnFilesTabShowsDefaultSettings()`

Verifies the default state of the **File and Code Templates** settings page: breadcrumbs, back/forward navigation, scheme, **Files** tab, built-in **Class** template, toolbar, template body, checkboxes, description, and dialog buttons.

Uses `startIdeWithoutProject()`.

### `revertChangesDiscardsUnsavedClassTemplateEditorChanges()`

Verifies that unsaved changes to the built-in Class template can be discarded via **Revert changes**, and that the default template is restored after **OK** and reopening Settings.

Uses `startIdeWithoutProject()`.

### `newJavaClassIsCreatedFromDefaultClassTemplate()`

Creates a new Java class in the sample Maven project `simple-java-maven-app` and verifies that the generated `.java` file matches the default **Class** file template.

Uses `startIdeWithMavenProject()`.

## Notes

- IDE Starter downloads a clean IntelliJ IDEA build automatically.
- Optional dialogs (for example, **Add File to Git**) are dismissed when shown to keep tests stable across different VCS settings.
