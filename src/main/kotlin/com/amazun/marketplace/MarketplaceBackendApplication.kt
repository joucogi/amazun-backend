package com.amazun.marketplace

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MarketplaceBackendApplication

fun main(args: Array<String>) {
	runApplication<MarketplaceBackendApplication>(*args)
}
