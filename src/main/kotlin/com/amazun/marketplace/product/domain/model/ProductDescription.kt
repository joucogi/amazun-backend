package com.amazun.marketplace.product.domain.model

/**
 * Value object guarding the invariants of a product description.
 */
@JvmInline
value class ProductDescription(val value: String) {
	init {
		require(value.isNotBlank()) { "Product description must not be blank" }
		require(value.length <= MAX_LENGTH) {
			"Product description must not exceed $MAX_LENGTH characters"
		}
	}

	companion object {
		const val MAX_LENGTH = 2000
	}
}
