package filetemplates

import com.intellij.driver.sdk.ui.components.UiComponent.Companion.waitFound
import com.intellij.driver.sdk.ui.components.common.codeEditor
import com.intellij.driver.sdk.ui.components.common.ideFrame
import com.intellij.driver.sdk.ui.components.common.toolwindows.projectView
import com.intellij.driver.sdk.ui.components.common.welcomeScreen
import com.intellij.driver.sdk.ui.components.elements.popup
import com.intellij.driver.sdk.ui.components.settings.settingsDialog
import com.intellij.driver.sdk.ui.ui
import com.intellij.ide.starter.driver.engine.runIdeWithDriver
import filetemplates.data.*
import filetemplates.data.FileTemplateTestData.TEMPLATE_EDIT_MARKER
import filetemplates.helper.*
import io.qameta.allure.Epic
import io.qameta.allure.Feature
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import kotlin.time.Duration.Companion.minutes

/**
 * UI tests for Settings → Editor → File and Code Templates (built-in Class template).
 * Run with Driver via runIdeWithDriver.
 */
@Epic("File and Code Templates")
@Feature("Built-in Class template")
@DisplayName("Settings → Editor → File and Code Templates")
class FileAndCodeTemplatesJavaClassTests {

  @Test
  @DisplayName("Default built-in Class template on Files tab (Settings, no project)")
  fun builtInClassTemplateOnFilesTabShowsDefaultSettings() {
    val testContext = startIdeWithoutProject()
    testContext.runIdeWithDriver().useDriverAndCloseIde {
      welcomeScreen {
        openSettingsDialog()

        settingsDialog {
          openFileAndCodeTemplatesSection()
          assertFileAndCodeTemplatesBreadcrumbs()
          assertRevertChangesLink(visible = false)
          assertSettingsNavigationArrowsVisible()

          content {
            assertSchemeIsDefault()
            assertFilesTabIsSelected()
            assertBuiltInClassTemplateToolbar()
            selectClassTemplate()
            assertDefaultJavaClassTemplateBody()
            assertClassTemplateCheckboxes()
            assertClassTemplateDescriptionVisible()
          }

          assertDialogButtonsVisible()
          assertApplyButtonStatus(enabled = false)
          cancelAndWaitClosed()
        }
      }
    }
  }

  @Test
  @DisplayName("Revert changes discards unsaved Class template editor changes")
  fun revertChangesDiscardsUnsavedClassTemplateEditorChanges() {
    val testContext = startIdeWithoutProject()
    testContext.runIdeWithDriver().useDriverAndCloseIde {
      welcomeScreen {
        openSettingsDialog()

        settingsDialog {
          openFileAndCodeTemplatesSection()

          content {
            selectClassTemplate()
            appendToClassTemplateBody(marker = TEMPLATE_EDIT_MARKER)
          }

          assertRevertChangesLink(visible = true)
          assertApplyButtonStatus(enabled = true)
          revertChangesLink().click()
          assertRevertChangesLink(visible = false)
          assertApplyButtonStatus(enabled = false)
          okAndWaitClosed()
        }
      }

      // Reopen Settings — default Class template should be persisted
      welcomeScreen {
        openSettingsDialog()

        settingsDialog {
          content {
            selectClassTemplate()
            assertDefaultJavaClassTemplateBody()
          }

          assertRevertChangesLink(visible = false)
          assertApplyButtonStatus(enabled = false)
          okAndWaitClosed()
        }
      }
    }
  }

  @Test
  @DisplayName("New Java class uses default Class file template (Maven project)")
  fun newJavaClassIsCreatedFromDefaultClassTemplate() {
    val className = "TemplateTest${System.currentTimeMillis()}"
    val testContext = startIdeWithMavenProject()

    testContext.runIdeWithDriver().useDriverAndCloseIde {
      ideFrame {
        waitForIndicators(5.minutes)
        leftToolWindowToolbar.projectButton.open()

        projectView {
          selectPackageAndOpenNewJavaClassDialog()
        }
      }

      ui.popup().waitFound().submitNewJavaClass(className)
      ui.dismissAddToGitDialogIfShown()

      ideFrame {
        codeEditor().apply {
          waitFound()
          assertEquals(
            FileTemplateTestData.expectedClassFile(className),
            text,
            "New Java class $className does not match the default Class file template",
          )
        }
      }
    }
  }
}
