package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.service.ListProductsService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Inbound (driving) REST adapter for the list-products use case.
 */
@RestController
@RequestMapping("/api/products")
class ListProductsController(
	private val listProductsService: ListProductsService,
) {

	@GetMapping
	fun list(): List<ProductResponse> =
		listProductsService.listAll().map(ProductResponse::from)
}
