plugins {
    id("org.springframework.boot")
    id("org.graalvm.buildtools.native")
    id("java")
}

dependencies {
    // All modules
    implementation(project(":backend:shared-kernel"))
    implementation(project(":backend:modules:user"))
    implementation(project(":backend:modules:product"))
    implementation(project(":backend:modules:cart"))
    implementation(project(":backend:modules:order"))
    implementation(project(":backend:modules:payment"))
    implementation(project(":backend:modules:inventory"))
    implementation(project(":backend:modules:coupon"))
    implementation(project(":backend:modules:notification"))
    
    // BFF layers
    implementation(project(":backend:bff-customer"))
    implementation(project(":backend:bff-admin"))
    implementation(project(":backend:bff-mobile"))
    
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-security")
    
    // Database migrations
    implementation("org.flywaydb:flyway-core")
    implementation("org.flywaydb:flyway-database-postgresql")
    
    // Observability
    implementation("io.micrometer:micrometer-tracing-bridge-otel")
    implementation("io.opentelemetry:opentelemetry-exporter-otlp")
    
    // DevTools (development only)
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    
    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.testcontainers:junit-jupiter")
    testImplementation("org.testcontainers:postgresql")
}

springBoot {
    mainClass.set("com.ecommerce.EcommerceApplication")
}

graalvmNative {
    binaries {
        named("main") {
            imageName.set("ecommerce-backend")
            buildArgs.add("--enable-preview")
        }
    }
}
