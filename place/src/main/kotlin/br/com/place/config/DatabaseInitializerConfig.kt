package br.com.place.config

import io.r2dbc.spi.ConnectionFactory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.io.ClassPathResource
import org.springframework.r2dbc.connection.init.ConnectionFactoryInitializer
import org.springframework.r2dbc.connection.init.ResourceDatabasePopulator
import org.springframework.web.reactive.function.client.WebClient

@Configuration
class DatabaseInitializerConfig {

    @Bean
    fun initializer(connectionFactory: ConnectionFactory): ConnectionFactoryInitializer {
        val initializer = ConnectionFactoryInitializer()
        initializer.setConnectionFactory(connectionFactory)

        val populator = ResourceDatabasePopulator()

        // Primeiro schema (DDL), depois data (DML)
        populator.addScript(ClassPathResource("schema.sql"))
        populator.addScript(ClassPathResource("data.sql"))  // opcional

        initializer.setDatabasePopulator(populator)  // pode combinar ou separar

        return initializer
    }
}