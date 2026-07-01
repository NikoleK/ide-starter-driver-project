package filetemplates.helper

import com.intellij.driver.client.Remote
import com.intellij.driver.sdk.waitFor
import com.intellij.driver.sdk.ui.components.UiComponent
import com.intellij.driver.sdk.ui.remote.Component
import com.intellij.driver.sdk.ui.components.UiComponent.Companion.waitFound
import com.intellij.driver.sdk.ui.components.common.editor
import com.intellij.driver.sdk.ui.components.elements.accessibleComboBox
import com.intellij.driver.sdk.ui.components.elements.accessibleList
import com.intellij.driver.sdk.ui.components.elements.actionButton
import com.intellij.driver.sdk.ui.components.elements.checkBoxWithName
import com.intellij.driver.sdk.ui.components.elements.waitSelected
import com.intellij.driver.sdk.ui.components.settings.SettingsDialogUiComponent
import kotlin.time.Duration.Companion.seconds
import filetemplates.data.FileTemplateTestData
import org.junit.jupiter.api.Assertions.assertEquals

/**
 * Settings → Editor → File and Code Templates: private locator constants and Driver extension helpers.
 */
private object FileAndCodeTemplatesPage {
  const val SETTINGS_PATH_EDITOR = "Editor"
  const val SECTION_NAME = "File and Code Templates"
  const val REVERT_CHANGES_TEXT = "Revert changes"

  const val ACTION_LINK_CLASS = "com.intellij.ui.components.ActionLink"
  const val BREADCRUMBS_CLASS = "Breadcrumbs"
  const val EDITOR_TABS_CLASS = "JBEditorTabs"
  const val ACTION_BUTTON_CLASS = "ActionButton"
  const val SCHEMES_COMBO_CLASS = "SchemesCombo"

  const val FILES_TAB = "Files"
  const val SCHEME_DEFAULT = "Default"

  const val REFORMAT_CHECKBOX = "Reformat according to style"
  const val LIVE_TEMPLATES_CHECKBOX = "Enable Live Templates"

  const val ICON_ADD = "add.svg"
  const val ICON_ADD_FILE = "addFile.svg"
  const val ICON_REMOVE = "remove.svg"
  const val ICON_COPY = "copy.svg"
  const val ICON_REVERT = "revert.svg"
  const val ICON_NAVIGATION_BACK = "left.svg"
  const val ICON_NAVIGATION_FORWARD = "right.svg"

  const val CREATE_TEMPLATE_ACTION = "Create Template"
  const val CREATE_CHILD_TEMPLATE_FILE_ACTION = "Create Child Template File"
  const val REMOVE_TEMPLATE_ACTION = "Remove Template"
  const val COPY_TEMPLATE_ACTION = "Copy Template"
  const val REVERT_TEMPLATE_ACTION = "Revert to Original Template"

  const val NAVIGATION_BACK_ACTION = "Back"
  const val NAVIGATION_FORWARD_ACTION = "Forward"
}

fun SettingsDialogUiComponent.openFileAndCodeTemplatesSection() {
  openTreeSettingsSection(
    FileAndCodeTemplatesPage.SETTINGS_PATH_EDITOR,
    FileAndCodeTemplatesPage.SECTION_NAME,
  )
}

fun SettingsDialogUiComponent.cancelAndWaitClosed() {
  cancelButton.click()
  waitNotFound()
}

fun SettingsDialogUiComponent.okAndWaitClosed() {
  okButton.click()
  waitNotFound()
}

fun SettingsDialogUiComponent.assertDialogButtonsVisible() {
  okButton.waitFound()
  cancelButton.waitFound()
  applyButton.waitFound()
}

fun UiComponent.selectClassTemplate() {
  accessibleList().clickItem(FileTemplateTestData.CLASS_TEMPLATE_NAME)
}

fun UiComponent.assertFilesTabIsSelected() {
  waitFor(message = "Files tab should be selected in File and Code Templates") {
    x {
      and(
        byClass(FileAndCodeTemplatesPage.EDITOR_TABS_CLASS),
        "contains(@asString,'selected=${FileAndCodeTemplatesPage.FILES_TAB}')",
      )
    }.present()
  }
}

fun SettingsDialogUiComponent.assertFileAndCodeTemplatesBreadcrumbs() {
  val breadcrumbs = x { byClass(FileAndCodeTemplatesPage.BREADCRUMBS_CLASS) }
    .waitFound()
  breadcrumbs.waitOneContainsText(
    FileAndCodeTemplatesPage.SETTINGS_PATH_EDITOR,
    message = "Breadcrumbs should contain Editor",
  )
  breadcrumbs.waitOneContainsText(
    FileAndCodeTemplatesPage.SECTION_NAME,
    message = "Breadcrumbs should contain File and Code Templates",
  )
}

fun SettingsDialogUiComponent.assertSettingsNavigationArrowsVisible() {
  waitFor(message = "${FileAndCodeTemplatesPage.NAVIGATION_BACK_ACTION} navigation button should be visible in Settings header") {
    actionButtonByIcon(FileAndCodeTemplatesPage.ICON_NAVIGATION_BACK).present()
  }
  waitFor(message = "${FileAndCodeTemplatesPage.NAVIGATION_FORWARD_ACTION} navigation button should be visible in Settings header") {
    actionButtonByIcon(FileAndCodeTemplatesPage.ICON_NAVIGATION_FORWARD).present()
  }
}

private fun UiComponent.actionButtonByIcon(icon: String) =
  actionButton {
    and(
      byClass(FileAndCodeTemplatesPage.ACTION_BUTTON_CLASS),
      byAttribute("myicon", icon),
    )
  }

private fun UiComponent.waitActionButtonEnabled(icon: String, enabled: Boolean, message: String) {
  waitFor(message = message, timeout = 10.seconds) {
    actionButtonByIcon(icon).isEnabled() == enabled
  }
}

fun UiComponent.assertBuiltInClassTemplateToolbar() {
  waitActionButtonEnabled(
    icon = FileAndCodeTemplatesPage.ICON_ADD,
    enabled = true,
    message = "${FileAndCodeTemplatesPage.CREATE_TEMPLATE_ACTION} should be active on the built-in Class template toolbar",
  )
  waitActionButtonEnabled(
    icon = FileAndCodeTemplatesPage.ICON_ADD_FILE,
    enabled = false,
    message = "${FileAndCodeTemplatesPage.CREATE_CHILD_TEMPLATE_FILE_ACTION} should be inactive on the built-in Class template toolbar",
  )
  waitActionButtonEnabled(
    icon = FileAndCodeTemplatesPage.ICON_REMOVE,
    enabled = false,
    message = "${FileAndCodeTemplatesPage.REMOVE_TEMPLATE_ACTION} should be inactive on the built-in Class template toolbar",
  )
  waitActionButtonEnabled(
    icon = FileAndCodeTemplatesPage.ICON_COPY,
    enabled = true,
    message = "${FileAndCodeTemplatesPage.COPY_TEMPLATE_ACTION} should be active on the built-in Class template toolbar",
  )
  waitActionButtonEnabled(
    icon = FileAndCodeTemplatesPage.ICON_REVERT,
    enabled = false,
    message = "${FileAndCodeTemplatesPage.REVERT_TEMPLATE_ACTION} should be inactive on the built-in Class template toolbar",
  )
}

fun UiComponent.assertDefaultJavaClassTemplateBody() {
  assertEquals(
    FileTemplateTestData.CLASS_TEMPLATE_BODY,
    editor().waitFound().text,
    "Built-in Java Class file template body does not match the default",
  )
}

fun UiComponent.assertSchemeIsDefault() {
  assertEquals(
    FileAndCodeTemplatesPage.SCHEME_DEFAULT,
    accessibleComboBox { byClass(FileAndCodeTemplatesPage.SCHEMES_COMBO_CLASS) }.waitFound().getSelectedItem(),
    "Scheme should be Default",
  )
}

fun UiComponent.assertClassTemplateCheckboxes() {
  checkBoxWithName(FileAndCodeTemplatesPage.REFORMAT_CHECKBOX).waitSelected(selected = true)
  checkBoxWithName(FileAndCodeTemplatesPage.LIVE_TEMPLATES_CHECKBOX).waitSelected(selected = false)
}

private fun UiComponent.classTemplateDescriptionPane(): UiComponent =
  x { byClass("JEditorPane") }

private fun UiComponent.classTemplateDescriptionText(): String =
  driver.cast(component, RemoteJTextComponent::class).getText()

private fun normalizeDescriptionText(text: String): String {
  val withoutTags = text
    .replace(Regex("<br\\s*/?>", RegexOption.IGNORE_CASE), " ")
    .replace(Regex("<[^>]+>"), " ")
    .replace("&quot;", "\"")
    .replace("&#160;", " ")
    .replace("&nbsp;", " ")
  return withoutTags.replace(Regex("\\s+"), " ").trim()
}

/**
 * Description is HTML in a [JEditorPane]. [JTextComponent.getText] reads the document via remote Driver API;
 * tags and entities are stripped before compare.
 */
fun UiComponent.assertClassTemplateDescriptionVisible() {
  waitFor(message = "Description label should be visible for the Class template") {
    x { byVisibleText("Description:") }.present()
  }
  val description = classTemplateDescriptionPane().waitFound()

  val actual = normalizeDescriptionText(description.classTemplateDescriptionText())
  val expected = normalizeDescriptionText(FileTemplateTestData.CLASS_TEMPLATE_DESCRIPTION)
  assertEquals(expected, actual, "Class template Description does not match the default")
}

fun UiComponent.appendToClassTemplateBody(marker: String) {
  editor().click()
  editor().keyboard { typeText(marker) }
}

fun SettingsDialogUiComponent.assertApplyButtonStatus(enabled: Boolean) {
  waitFor(
    message = "Apply button should be ${if (enabled) "active" else "inactive"}",
    timeout = 10.seconds,
  ) {
    applyButton.isEnabled() == enabled
  }
}

fun SettingsDialogUiComponent.revertChangesLink(): UiComponent =
  x {
    and(
      byType(FileAndCodeTemplatesPage.ACTION_LINK_CLASS),
      byVisibleText(FileAndCodeTemplatesPage.REVERT_CHANGES_TEXT),
    )
  }

fun SettingsDialogUiComponent.assertRevertChangesLink(visible: Boolean) {
  waitFor(message = "Revert changes link should be ${if (visible) "visible" else "not visible"}") {
    revertChangesLink().present() == visible
  }
}

@Remote("javax.swing.text.JTextComponent")
private interface RemoteJTextComponent : Component {
  fun getText(): String
}
