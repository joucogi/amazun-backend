package com.amazun.marketplace.product.infrastructure.persistence

import com.amazun.marketplace.product.domain.model.Money
import com.amazun.marketplace.product.domain.model.Product
import com.amazun.marketplace.product.domain.model.ProductDescription
import com.amazun.marketplace.product.domain.model.ProductId
import com.amazun.marketplace.product.domain.model.ProductName
import com.amazun.marketplace.product.domain.model.Stock

/**
 * Translates between the domain aggregate and the JPA persistence model.
 */
object ProductPersistenceMapper {

	fun toDomain(entity: ProductJpaEntity): Product = Product.reconstitute(
		id = ProductId(entity.id),
		name = ProductName(entity.name),
		description = ProductDescription(entity.description),
		price = Money(entity.price),
		stock = Stock(entity.stock),
		createdAt = entity.createdAt,
	)

	fun toJpaEntity(product: Product): ProductJpaEntity = ProductJpaEntity(
		id = product.id.value,
		name = product.name.value,
		description = product.description.value,
		price = product.price.amount,
		stock = product.stock.units,
		createdAt = product.createdAt,
	)
}
