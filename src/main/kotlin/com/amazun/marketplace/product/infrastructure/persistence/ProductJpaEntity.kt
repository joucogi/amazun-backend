package com.amazun.marketplace.product.infrastructure.persistence

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

/**
 * JPA persistence model. It is intentionally separate from the domain [Product]
 * aggregate so that mapping/ORM concerns never leak into the domain.
 */
@Entity
@Table(name = "products")
class ProductJpaEntity(
	@Column(nullable = false)
	var name: String,

	@Column(nullable = false, length = 2000)
	var description: String,

	@Column(nullable = false, precision = 12, scale = 2)
	var price: BigDecimal,

	@Column(nullable = false)
	var stock: Int,

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long? = null,

	@Column(nullable = false, updatable = false)
	val createdAt: Instant = Instant.now(),
)
