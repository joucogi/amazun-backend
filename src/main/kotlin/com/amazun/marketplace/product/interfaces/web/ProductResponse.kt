package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.domain.model.Product
import java.math.BigDecimal
import java.time.Instant

/**
 * Web representation of a product, decoupling the API contract from the domain
 * model so the two can evolve independently.
 */
data class ProductResponse(
	val id: Long,
	val name: String,
	val description: String,
	val price: BigDecimal,
	val stock: Int,
	val createdAt: Instant,
) {
	companion object {
		fun from(product: Product) = ProductResponse(
			id = requireNotNull(product.id) { "A persisted product must have an id" }.value,
			name = product.name.value,
			description = product.description.value,
			price = product.price.amount,
			stock = product.stock.units,
			createdAt = product.createdAt,
		)
	}
}
