package com.amazun.marketplace.product.application.port.inbound

import com.amazun.marketplace.product.domain.model.Product
import java.math.BigDecimal

/**
 * Driving port: register a new product in the catalog.
 */
interface CreateProductUseCase {
	fun create(command: CreateProductCommand): Product
}

/**
 * Framework-agnostic input model for [CreateProductUseCase]. It carries raw
 * values; the application service turns them into domain value objects, which
 * is where the invariants are enforced.
 */
data class CreateProductCommand(
	val name: String,
	val description: String,
	val price: BigDecimal,
	val stock: Int,
)
