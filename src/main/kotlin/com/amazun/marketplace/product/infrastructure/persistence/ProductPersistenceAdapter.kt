package com.amazun.marketplace.product.infrastructure.persistence

import com.amazun.marketplace.product.application.port.outbound.ProductRepository
import com.amazun.marketplace.product.domain.model.Product
import com.amazun.marketplace.product.domain.model.ProductId
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Component

/**
 * Outbound (driven) persistence adapter. It implements the application's
 * [ProductRepository] port using Spring Data JPA, mapping between the domain
 * aggregate and the JPA entity.
 */
@Component
class ProductPersistenceAdapter(
	private val jpaRepository: ProductJpaRepository,
) : ProductRepository {

	override fun save(product: Product): Product {
		val saved = jpaRepository.save(ProductPersistenceMapper.toJpaEntity(product))
		return ProductPersistenceMapper.toDomain(saved)
	}

	override fun findById(id: ProductId): Product? =
		jpaRepository.findByIdOrNull(id.value)?.let(ProductPersistenceMapper::toDomain)

	override fun findAll(): List<Product> =
		jpaRepository.findAll().map(ProductPersistenceMapper::toDomain)

	override fun deleteById(id: ProductId) = jpaRepository.deleteById(id.value)

	override fun existsById(id: ProductId): Boolean = jpaRepository.existsById(id.value)
}
