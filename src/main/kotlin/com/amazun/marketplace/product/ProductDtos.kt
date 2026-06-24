package com.amazun.marketplace.product

import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.math.BigDecimal
import java.time.Instant

data class CreateProductRequest(
	@field:NotBlank
	@field:Size(max = 255)
	val name: String,

	@field:NotBlank
	@field:Size(max = 2000)
	val description: String,

	@field:DecimalMin(value = "0.0", inclusive = false)
	val price: BigDecimal,

	@field:Min(0)
	val stock: Int,
)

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
			id = requireNotNull(product.id),
			name = product.name,
			description = product.description,
			price = product.price,
			stock = product.stock,
			createdAt = product.createdAt,
		)
	}
}
