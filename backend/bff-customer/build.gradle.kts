plugins {
    id("java-library")
}

dependencies {
    implementation(project(":backend:shared-kernel"))
    implementation(project(":backend:modules:user"))
    implementation(project(":backend:modules:product"))
    implementation(project(":backend:modules:cart"))
    implementation(project(":backend:modules:order"))
    implementation(project(":backend:modules:payment"))
    implementation(project(":backend:modules:coupon"))
    
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    
    // GraphQL
    implementation("org.springframework.boot:spring-boot-starter-graphql")
    
    // gRPC client
    implementation("net.devh:grpc-client-spring-boot-starter:3.1.0.RELEASE")
    
    // JWT
    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")
}
