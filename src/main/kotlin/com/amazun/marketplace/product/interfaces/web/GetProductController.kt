package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.port.inbound.GetProductUseCase
import com.amazun.marketplace.product.domain.model.ProductId
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Inbound (driving) REST adapter for the get-product use case.
 */
@RestController
@RequestMapping("/api/products")
class GetProductController(
	private val getProductUseCase: GetProductUseCase,
) {

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long): ProductResponse =
		ProductResponse.from(getProductUseCase.getById(ProductId(id)))
}
