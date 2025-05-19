plugins {
    java
    id("org.springframework.boot") version "3.4.2"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "be.kdg.integration4"
version = "0.0.1-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Spring Boot starters
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-security") // Security

    // Thymeleaf extras for Spring Security
    implementation("org.thymeleaf.extras:thymeleaf-extras-springsecurity6")

    // Lombok
    implementation("org.projectlombok:lombok:1.18.24")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    annotationProcessor("org.projectlombok:lombok")

    // Apache POI for Excel handling
    implementation("org.apache.poi:poi-ooxml:5.2.3")

    // MapStruct for mapping
    implementation("org.mapstruct:mapstruct:1.6.3")
    annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")

    // WebJars for Bootstrap and Bootstrap Icons
    runtimeOnly("org.webjars.npm:bootstrap-icons:1.11.1")
    runtimeOnly("org.webjars:bootstrap:5.3.3")

    // PostgreSQL driver
    runtimeOnly("org.postgresql:postgresql")

    // Spring Boot DevTools for development
    developmentOnly("org.springframework.boot:spring-boot-devtools")

    // Testing dependencies
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.security:spring-security-test") // Security testing
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    //Annotation scanning
    implementation("org.reflections:reflections:0.10.2")
    implementation ("com.opencsv:opencsv:5.7.1")

    //emailing
    implementation("org.springframework.boot:spring-boot-starter-mail")

    //QR-generation
    implementation ("com.google.zxing:core:3.5.1")
    implementation ("com.google.zxing:javase:3.5.1")

    //Azure-sql-server 
    implementation ("com.microsoft.sqlserver:mssql-jdbc:12.8.1.jre11")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
