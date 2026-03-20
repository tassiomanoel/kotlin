package br.com.place

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PlaceApp

fun main(args: Array<String>) {
    runApplication<PlaceApp>(*args)
}