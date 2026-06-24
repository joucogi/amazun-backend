package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.port.inbound.CreateProductCommand
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.math.BigDecimal

/**
 * Web request payload. Bean Validation here gives callers fast, descriptive
 * 400 responses at the boundary; the domain value objects remain the ultimate
 * source of truth for the invariants.
 */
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
) {
	fun toCommand() = CreateProductCommand(
		name = name,
		description = description,
		price = price,
		stock = stock,
	)
}
