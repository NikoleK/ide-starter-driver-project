package filetemplates.data

import com.intellij.ide.starter.models.IdeInfo
import com.intellij.ide.starter.project.GitHubProject
import com.intellij.ide.starter.project.TestCaseTemplate
import com.intellij.tools.ide.starter.product.idea.ultimate.IdeaUltimate

/**
 * Sample projects for IDE Starter test cases.
 */
object TestProjects : TestCaseTemplate(IdeInfo.Companion.IdeaUltimate) {

  val MavenSimpleApp = withProject(
    GitHubProject.fromGithub(
      branchName = "master",
      repoRelativeUrl = "jenkins-docs/simple-java-maven-app",
    ),
  )
}