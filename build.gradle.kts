plugins {
    java
    id("io.ebean") version "19.2.0"
}

java { toolchain { languageVersion.set(JavaLanguageVersion.of(17)) } }

repositories { mavenCentral() }

dependencies {
    implementation(platform("io.ebean:ebean-bom:19.2.0"))
    implementation("io.ebean:ebean")
    testImplementation("io.ebean:ebean-test")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("com.microsoft.sqlserver:mssql-jdbc:11.2.0.jre17")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
    testLogging { events("failed") }
}
