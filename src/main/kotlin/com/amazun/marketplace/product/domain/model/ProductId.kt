package com.amazun.marketplace.product.domain.model

import java.util.UUID

/**
 * Identity of a [Product] aggregate. A strongly-typed wrapper around a UUID
 * that prevents accidentally mixing ids of different aggregates. The identity
 * is assigned by the domain when the aggregate is created, so a [Product] is
 * always identifiable — there is no "not yet persisted" state.
 */
@JvmInline
value class ProductId(val value: UUID) {
	companion object {
		/** Mints a fresh, unique identity for a brand-new product. */
		fun newId(): ProductId = ProductId(UUID.randomUUID())
	}
}
