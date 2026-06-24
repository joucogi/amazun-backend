package com.amazun.marketplace.product.infrastructure.persistence

import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

/**
 * Spring Data JPA repository for [ProductJpaEntity]. Used internally by the
 * persistence adapter; the rest of the application never sees it.
 */
interface ProductJpaRepository : JpaRepository<ProductJpaEntity, UUID>
