package com.amazun.marketplace.product.domain.model

/**
 * Value object guarding the invariants of a product name.
 */
@JvmInline
value class ProductName(val value: String) {
	init {
		require(value.isNotBlank()) { "Product name must not be blank" }
		require(value.length <= MAX_LENGTH) {
			"Product name must not exceed $MAX_LENGTH characters"
		}
	}

	companion object {
		const val MAX_LENGTH = 255
	}
}
