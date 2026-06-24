package com.amazun.marketplace.product.domain

import com.amazun.marketplace.common.ResourceNotFoundException
import com.amazun.marketplace.product.domain.model.ProductId

/**
 * Raised when an operation references a product that does not exist.
 */
class ProductNotFoundException(id: ProductId) :
	ResourceNotFoundException("Product ${id.value} not found")
