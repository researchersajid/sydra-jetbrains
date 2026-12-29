plugins {
    java
    id("org.jetbrains.intellij.platform")
}
java { toolchain { languageVersion = JavaLanguageVersion.of(21) } }
dependencies {
    intellijPlatform {
        create(providers.gradleProperty("platformType"), providers.gradleProperty("platformVersion"))
    }
    testImplementation("junit:junit:4.13.2")
}
intellijPlatform {
    pluginConfiguration {
        version = project.version.toString()
        ideaVersion { sinceBuild = "242"; untilBuild = "261.*" }
    }
    publishing { token = providers.environmentVariable("PUBLISH_TOKEN") }
}
tasks { test { useJUnit() } }
