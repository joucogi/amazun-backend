package com.amazun.marketplace.product.domain.model

/**
 * Identity of a [Product] aggregate. A strongly-typed wrapper around the raw
 * persistence id that prevents accidentally mixing ids of different aggregates.
 */
@JvmInline
value class ProductId(val value: Long) {
	init {
		require(value > 0) { "Product id must be a positive number" }
	}
}
