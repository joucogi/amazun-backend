package com.amazun.marketplace.product.domain.model

import java.time.Instant

/**
 * Aggregate root of the product catalog.
 *
 * This is a pure domain model: it has no knowledge of persistence, web, or any
 * framework. It is always created through one of the factory methods so its
 * invariants hold for the entire lifetime of the instance.
 */
class Product private constructor(
	val id: ProductId,
	name: ProductName,
	description: ProductDescription,
	price: Money,
	stock: Stock,
	val createdAt: Instant,
) {
	var name: ProductName = name
		private set
	var description: ProductDescription = description
		private set
	var price: Money = price
		private set
	var stock: Stock = stock
		private set

	fun rename(newName: ProductName) {
		this.name = newName
	}

	fun describeAs(newDescription: ProductDescription) {
		this.description = newDescription
	}

	fun changePriceTo(newPrice: Money) {
		this.price = newPrice
	}

	fun restock(quantity: Int) {
		this.stock = stock.increaseBy(quantity)
	}

	fun reduceStock(quantity: Int) {
		this.stock = stock.decreaseBy(quantity)
	}

	companion object {
		/** Creates a brand-new product with a freshly minted identity. */
		fun create(
			name: ProductName,
			description: ProductDescription,
			price: Money,
			stock: Stock,
			id: ProductId = ProductId.newId(),
			createdAt: Instant = Instant.now(),
		): Product = Product(
			id = id,
			name = name,
			description = description,
			price = price,
			stock = stock,
			createdAt = createdAt,
		)

		/** Rebuilds an existing product from its persisted state. */
		fun reconstitute(
			id: ProductId,
			name: ProductName,
			description: ProductDescription,
			price: Money,
			stock: Stock,
			createdAt: Instant,
		): Product = Product(
			id = id,
			name = name,
			description = description,
			price = price,
			stock = stock,
			createdAt = createdAt,
		)
	}
}
