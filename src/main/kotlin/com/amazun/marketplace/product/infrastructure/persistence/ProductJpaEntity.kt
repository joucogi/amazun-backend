package com.amazun.marketplace.product.infrastructure.persistence

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

/**
 * JPA persistence model. It is intentionally separate from the domain [Product]
 * aggregate so that mapping/ORM concerns never leak into the domain.
 *
 * The identity is a UUID assigned by the domain (not database-generated), so the
 * column is a plain assigned primary key.
 */
@Entity
@Table(name = "products")
class ProductJpaEntity(
	@Id
	val id: UUID,

	@Column(nullable = false)
	var name: String,

	@Column(nullable = false, length = 2000)
	var description: String,

	@Column(nullable = false, precision = 12, scale = 2)
	var price: BigDecimal,

	@Column(nullable = false)
	var stock: Int,

	@Column(nullable = false, updatable = false)
	val createdAt: Instant = Instant.now(),
)
