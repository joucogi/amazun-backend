package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.service.GetProductService
import com.amazun.marketplace.product.domain.model.ProductId
import java.util.UUID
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
	private val getProductService: GetProductService,
) {

	@GetMapping("/{id}")
	fun get(@PathVariable id: UUID): ProductResponse =
		ProductResponse.from(getProductService.getById(ProductId(id)))
}
