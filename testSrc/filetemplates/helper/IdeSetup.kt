package filetemplates.helper

import com.intellij.ide.starter.ide.IDETestContext
import com.intellij.ide.starter.junit5.hyphenateWithClass
import com.intellij.ide.starter.models.IdeInfo
import com.intellij.ide.starter.models.TestCase
import com.intellij.ide.starter.project.NoProject
import com.intellij.ide.starter.runner.CurrentTestMethod
import com.intellij.ide.starter.runner.Starter
import com.intellij.ide.starter.sdk.JdkDownloaderFacade
import com.intellij.tools.ide.starter.product.idea.ultimate.IdeaUltimate
import filetemplates.data.TestProjects

/**
 * IDE Starter setup for UI tests.
 * Creates isolated IDE test contexts for no-project and Maven-project scenarios.
 */
fun startIdeWithoutProject(): IDETestContext = Starter
  .newContext(CurrentTestMethod.hyphenateWithClass(), TestCase(IdeInfo.IdeaUltimate, NoProject))

fun startIdeWithMavenProject(): IDETestContext = Starter
  .newContext(CurrentTestMethod.hyphenateWithClass(), TestProjects.MavenSimpleApp)
  .setupSdk(JdkDownloaderFacade.jdk21.toSdk())
  .prepareProjectCleanImport()
