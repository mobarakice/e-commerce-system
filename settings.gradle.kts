rootProject.name = "e-commerce-system"

// Backend modules
include(":backend:app")
include(":backend:shared-kernel")
include(":backend:api-gateway")

// BFF modules
include(":backend:bff-customer")
include(":backend:bff-admin")
include(":backend:bff-mobile")

// Core business modules
include(":backend:modules:user")
include(":backend:modules:product")
include(":backend:modules:cart")
include(":backend:modules:order")
include(":backend:modules:payment")
include(":backend:modules:inventory")
include(":backend:modules:coupon")
include(":backend:modules:notification")

// Frontend apps
include(":apps:web-customer")
include(":apps:web-admin")

// Mobile app (Gradle composite build for KMP)
includeBuild("apps/mobile-customer") {
    dependencySubstitution {
        substitute(module("com.ecommerce:shared")).using(project(":shared"))
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT)
    repositories {
        mavenCentral()
        google()
        gradlePluginPortal()
    }
}

// Enable build cache and configuration cache
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
