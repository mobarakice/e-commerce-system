import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    id("java")
    id("org.springframework.boot") version "4.0.0" apply false
    id("io.spring.dependency-management") version "1.1.7" apply false
    id("org.graalvm.buildtools.native") version "0.10.4" apply false
    id("com.google.protobuf") version "0.9.4" apply false
}

allprojects {
    group = "com.ecommerce"
    version = "1.0.0-SNAPSHOT"
}

subprojects {
    apply(plugin = "java")
    
    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(25))
            vendor.set(JvmVendorSpec.GRAALVM_CE)
        }
    }
    
    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.compilerArgs.addAll(listOf(
            "--enable-preview",
            "-parameters"
        ))
    }
    
    tasks.withType<Test> {
        useJUnitPlatform()
        jvmArgs("--enable-preview")
        testLogging {
            exceptionFormat = TestExceptionFormat.FULL
        }
    }
}

// Configure Spring Boot modules
configure(subprojects.filter { it.path.startsWith(":backend") }) {
    apply(plugin = "io.spring.dependency-management")
    
    dependencies {
        "implementation"(platform("org.springframework.boot:spring-boot-dependencies:4.0.0"))
        
        "testImplementation"("org.springframework.boot:spring-boot-starter-test")
        "testImplementation"("org.testcontainers:junit-jupiter")
    }
}
