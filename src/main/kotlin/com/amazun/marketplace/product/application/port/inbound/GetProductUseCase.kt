package com.amazun.marketplace.product.application.port.inbound

import com.amazun.marketplace.product.domain.model.Product
import com.amazun.marketplace.product.domain.model.ProductId

/**
 * Driving port: fetch a single product by its identity.
 */
interface GetProductUseCase {
	fun getById(id: ProductId): Product
}
