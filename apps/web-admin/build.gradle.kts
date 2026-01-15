plugins {
    id("java")
    id("org.springframework.boot")
    id("com.vaadin") version "25.0.0"
}

val vaadinVersion = "25.0.0"

dependencies {
    // Vaadin
    implementation(platform("com.vaadin:vaadin-bom:$vaadinVersion"))
    implementation("com.vaadin:vaadin-spring-boot-starter")
    
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    
    // Backend module access
    implementation(project(":backend:shared-kernel"))
    implementation(project(":backend:modules:user"))
    implementation(project(":backend:modules:product"))
    implementation(project(":backend:modules:order"))
    implementation(project(":backend:modules:inventory"))
    implementation(project(":backend:modules:coupon"))
    implementation(project(":backend:modules:payment"))
    
    // DevTools
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    
    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("com.vaadin:vaadin-testbench")
}

vaadin {
    productionMode = false
}
