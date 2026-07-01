plugins {
  kotlin("jvm") version "2.3.0"
  id("io.qameta.allure") version "4.1.0"
}

repositories {
  mavenCentral()
  maven(url = "https://cache-redirector.jetbrains.com/intellij-dependencies")
  maven(url = "https://www.jetbrains.com/intellij-repository/releases")
  maven(url = "https://www.jetbrains.com/intellij-repository/snapshots")
  maven(url = "https://download.jetbrains.com/teamcity-repository")
  maven(url = "https://cache-redirector.jetbrains.com/packages.jetbrains.team/maven/p/grazi/grazie-platform-public")
}

kotlin {
  jvmToolchain(25)
  sourceSets {
    getByName("test").kotlin.srcDirs("testSrc")
  }
}

sourceSets {
  test {
    resources {
      srcDir("resources")
    }
  }
}

dependencies {
  testImplementation("com.jetbrains.intellij.tools:ide-starter-squashed:LATEST-EAP-SNAPSHOT")
  testImplementation("com.jetbrains.intellij.tools:ide-starter-junit5:LATEST-EAP-SNAPSHOT")
  testImplementation("com.jetbrains.intellij.tools:ide-starter-product-idea-ultimate:LATEST-EAP-SNAPSHOT")
  testImplementation("com.jetbrains.intellij.tools:ide-starter-driver:LATEST-EAP-SNAPSHOT")
  testImplementation("com.jetbrains.intellij.tools:ide-performance-testing-commands:LATEST-EAP-SNAPSHOT")
  testImplementation("com.jetbrains.intellij.driver:driver-client:LATEST-EAP-SNAPSHOT")
  testImplementation("com.jetbrains.intellij.driver:driver-sdk:LATEST-EAP-SNAPSHOT")
  testImplementation("com.jetbrains.intellij.driver:driver-model:LATEST-EAP-SNAPSHOT")

  val junitBom = platform("org.junit:junit-bom:5.12.2")
  testImplementation(junitBom)
  testImplementation("org.junit.jupiter:junit-jupiter")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")

  testImplementation("io.qameta.allure:allure-junit5:2.29.1")
}

tasks.test {
  useJUnitPlatform()
  jvmArgs("--add-opens=java.base/sun.nio.fs=ALL-UNNAMED")

  doFirst {
    delete(layout.buildDirectory.dir("allure-results"))
  }

  testLogging {
    events("passed", "skipped", "failed", "standardOut", "standardError")
  }
}
