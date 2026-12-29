plugins {
    java
    id("org.jetbrains.intellij.platform") version "2.2.0" apply false
}

allprojects {
    group = "com.researchersajid"
    version = "1.0.0"
    repositories {
        mavenCentral()
        intellijPlatform { defaultRepositories() }
    }
}
