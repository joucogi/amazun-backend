package com.amazun.marketplace.product.application.port.inbound

import com.amazun.marketplace.product.domain.model.Product

/**
 * Driving port: list every product in the catalog.
 */
interface ListProductsUseCase {
	fun listAll(): List<Product>
}
