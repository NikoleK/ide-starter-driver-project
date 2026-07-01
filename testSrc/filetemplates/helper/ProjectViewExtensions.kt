package filetemplates.helper

import com.intellij.driver.sdk.invokeAction
import com.intellij.driver.sdk.ui.UiRobot
import com.intellij.driver.sdk.ui.components.UiComponent.Companion.waitFound
import com.intellij.driver.sdk.ui.components.common.toolwindows.ProjectViewToolWindowUi
import com.intellij.driver.sdk.ui.components.elements.PopupUiComponent
import com.intellij.driver.sdk.ui.components.elements.accessibleList
import com.intellij.driver.sdk.ui.components.elements.dialog
import com.intellij.driver.sdk.ui.components.elements.textField
import filetemplates.data.FileTemplateTestData

/**
 * Driver helpers for creating Java classes from the Project tool window.
 */
private val MAVEN_APP_PACKAGE_PATH = arrayOf(
  "simple-java-maven-app",
  "src",
  "main",
  "java",
  "com.mycompany.app",
)

fun ProjectViewToolWindowUi.selectMavenAppPackage(fullMatch: Boolean = false) {
  projectViewTree.expandAll()
  projectViewTree.waitFound().clickPath(*MAVEN_APP_PACKAGE_PATH, fullMatch = fullMatch)
}

fun ProjectViewToolWindowUi.openNewJavaClassDialog() {
  driver.invokeAction("NewClass", component = projectViewTree.component)
}

fun ProjectViewToolWindowUi.selectPackageAndOpenNewJavaClassDialog(fullMatch: Boolean = false) {
  selectMavenAppPackage(fullMatch)
  openNewJavaClassDialog()
}

fun PopupUiComponent.submitNewJavaClass(className: String) {
  click()
  accessibleList().clickItem(FileTemplateTestData.CLASS_TEMPLATE_NAME)
  textField().text = className
  keyboard { enter() }
}

private const val ADD_TO_GIT_DIALOG_TITLE = "Add File to Git"

fun UiRobot.dismissAddToGitDialogIfShown() {
  dialog(title = ADD_TO_GIT_DIALOG_TITLE).run {
    if (!present()) return
    waitFound()
    cancelButton.click()
  }
}
