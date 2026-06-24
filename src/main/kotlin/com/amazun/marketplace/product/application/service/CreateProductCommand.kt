package com.amazun.marketplace.product.application.service

import java.math.BigDecimal

/**
 * Framework-agnostic input model for [CreateProductService]. It carries raw
 * values; the service turns them into domain value objects, which is where the
 * invariants are enforced.
 */
data class CreateProductCommand(
	val name: String,
	val description: String,
	val price: BigDecimal,
	val stock: Int,
)
