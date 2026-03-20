plugins {
    kotlin("jvm") version "2.1.10"
    kotlin("plugin.serialization") version "1.9.22"
    kotlin("plugin.spring") version "2.0.20"
    id("org.springframework.boot") version "3.3.4"          // ajuste para a versão do Spring Boot que você está usando
    id("io.spring.dependency-management") version "1.1.6"
}

group = "br.com.place"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // --- COROUTINES ---
    // Essencial para funções 'suspend' e código assíncrono (não travar a interface)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // --- RETROFIT (Chamadas de API) ---
    // A biblioteca principal para comunicação com servidores via HTTP
    implementation("com.squareup.retrofit2:retrofit:2.9.0")

    // Conector que faz o Retrofit entender a serialização do Kotlin
    implementation("com.jakewharton.retrofit:retrofit2-kotlinx-serialization-converter:1.0.0")

    // Biblioteca oficial da JetBrains para lidar com JSON (converter texto da API em objetos)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.2")

    // Permite ver no console do IntelliJ os detalhes das requisições (URL, Headers, etc.)
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    implementation("org.springframework.boot:spring-boot-starter-webflux")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor")

    implementation("org.springframework.boot:spring-boot-starter-data-r2dbc")
    runtimeOnly("org.postgresql:r2dbc-postgresql")

    // Validação
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // Lombok (se usar)
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("io.projectreactor:reactor-test")

    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}