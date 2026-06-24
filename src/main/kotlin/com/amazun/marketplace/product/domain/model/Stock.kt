package com.amazun.marketplace.product.domain.model

/**
 * Value object representing the available units of a product. Encapsulates the
 * rules for increasing and decreasing the stock so the aggregate cannot reach
 * an invalid (negative) state.
 */
@JvmInline
value class Stock(val units: Int) {
	init {
		require(units >= 0) { "Stock cannot be negative" }
	}

	val isAvailable: Boolean get() = units > 0

	fun increaseBy(quantity: Int): Stock {
		require(quantity > 0) { "Restock quantity must be positive" }
		return Stock(units + quantity)
	}

	fun decreaseBy(quantity: Int): Stock {
		require(quantity > 0) { "Reduction quantity must be positive" }
		check(units - quantity >= 0) { "Insufficient stock: $units available, $quantity requested" }
		return Stock(units - quantity)
	}
}
