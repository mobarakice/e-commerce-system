plugins {
    id("java-library")
}

dependencies {
    implementation(project(":backend:shared-kernel"))
    
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-data-redis")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    
    // gRPC
    implementation("net.devh:grpc-spring-boot-starter:3.1.0.RELEASE")
    
    // JSON serialization for Redis
    implementation("com.fasterxml.jackson.core:jackson-databind")
    
    // Testing
    testImplementation("org.testcontainers:testcontainers")
}
