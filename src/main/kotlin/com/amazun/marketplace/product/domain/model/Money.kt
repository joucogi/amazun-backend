package com.amazun.marketplace.product.domain.model

import java.math.BigDecimal

/**
 * Value object representing a strictly positive monetary amount.
 */
@JvmInline
value class Money(val amount: BigDecimal) {
	init {
		require(amount > BigDecimal.ZERO) { "Money amount must be greater than zero" }
	}
}
