plugins {
    id("java-library")
}

dependencies {
    // gRPC
    api("io.grpc:grpc-stub:1.68.0")
    api("io.grpc:grpc-protobuf:1.68.0")
    api("com.google.protobuf:protobuf-java:4.29.0")
    
    // Validation
    api("jakarta.validation:jakarta.validation-api:3.1.0")
    
    // JSON
    api("com.fasterxml.jackson.core:jackson-databind")
    api("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
    
    // Domain events
    api("org.springframework:spring-context")
}
