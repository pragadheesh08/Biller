plugins {
    id("org.springframework.boot") version "3.5.7"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.flywaydb.flyway") version "13.13.0"
    java
}

repositories {
    // Use Maven Central for resolving dependencies.
    mavenCentral()
}

buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        classpath("org.flywaydb:flyway-database-postgresql:13.13.0")
    }
}

dependencies {
    // REST API
    implementation("org.springframework.boot:spring-boot-starter-web")

    // JDBC + DataSource + HikariCP
    implementation("org.springframework.boot:spring-boot-starter-jdbc")

    // Validation
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // PostgreSQL
    runtimeOnly("org.postgresql:postgresql")

    // OpenAPI / Swagger
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.15")

    // Flyway
    implementation("org.flywaydb:flyway-core")
    runtimeOnly("org.flywaydb:flyway-database-postgresql")
    implementation("org.flywaydb:flyway-database-postgresql")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.15")


    // Password hashing
    implementation("org.springframework.security:spring-security-crypto")

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    //Hashing
    implementation("org.springframework.security:spring-security-crypto:7.0.0")
    implementation("org.bouncycastle:bcprov-jdk18on:1.78.1")
    
    implementation("org.springframework.boot:spring-boot-starter-security")

    // JWT
    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")

    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")

    testCompileOnly("org.projectlombok:lombok")
    testAnnotationProcessor("org.projectlombok:lombok")
}

// Temporarily disabled testing
// testing {
//     suites {
//         // Configure the built-in test suite
//         val test = named<JvmTestSuite>("test") {
//             // Use JUnit Jupiter test framework
//             useJUnitJupiter("6.0.1")
//         }
//     }
// }

// Apply a specific Java toolchain to ease working on different environments.
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

flyway {
    url = "jdbc:postgresql://localhost:5432/biller"
    user = "postgres"
    password = System.getenv("FLYWAY_PASSWORD")

    locations = arrayOf(
        "filesystem:${project.projectDir}/src/main/resources/db/migration"
    )
}

tasks.register<JavaExec>("encodePassword") {
    group = "security"
    description = "Generates a Spring Security password hash"

    dependsOn(tasks.named("classes"))

    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("EncodePassword")

    standardInput = System.`in`
}