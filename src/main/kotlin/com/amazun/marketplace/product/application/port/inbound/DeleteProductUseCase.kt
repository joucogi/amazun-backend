package com.amazun.marketplace.product.application.port.inbound

import com.amazun.marketplace.product.domain.model.ProductId

/**
 * Driving port: remove a product from the catalog.
 */
interface DeleteProductUseCase {
	fun deleteById(id: ProductId)
}
