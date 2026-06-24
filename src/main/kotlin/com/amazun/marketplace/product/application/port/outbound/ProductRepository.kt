package com.amazun.marketplace.product.application.port.outbound

import com.amazun.marketplace.product.domain.model.Product
import com.amazun.marketplace.product.domain.model.ProductId

/**
 * Driven port describing how the application persists and retrieves products.
 *
 * It is expressed purely in terms of the domain model; the persistence
 * technology (JPA) lives in an adapter that implements this interface, keeping
 * the application and domain independent of any database concern.
 */
interface ProductRepository {
	fun save(product: Product): Product

	fun findById(id: ProductId): Product?

	fun findAll(): List<Product>

	fun deleteById(id: ProductId)

	fun existsById(id: ProductId): Boolean
}
