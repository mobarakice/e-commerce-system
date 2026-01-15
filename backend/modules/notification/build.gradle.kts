plugins {
    id("java-library")
}

dependencies {
    implementation(project(":backend:shared-kernel"))
    
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-amqp")
    implementation("org.springframework.boot:spring-boot-starter-mail")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    
    // gRPC
    implementation("net.devh:grpc-spring-boot-starter:3.1.0.RELEASE")
    
    // Template engine for emails
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    
    // Firebase for push notifications (optional)
    implementation("com.google.firebase:firebase-admin:9.3.0")
    
    // Testing
    testImplementation("org.testcontainers:rabbitmq")
}
