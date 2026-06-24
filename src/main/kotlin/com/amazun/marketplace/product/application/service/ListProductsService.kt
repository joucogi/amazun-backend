package com.amazun.marketplace.product.application.service

import com.amazun.marketplace.product.application.port.inbound.ListProductsUseCase
import com.amazun.marketplace.product.application.port.outbound.ProductRepository
import com.amazun.marketplace.product.domain.model.Product
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

/**
 * Application service for the list-products use case.
 */
@Service
@Transactional(readOnly = true)
class ListProductsService(
	private val productRepository: ProductRepository,
) : ListProductsUseCase {

	override fun listAll(): List<Product> = productRepository.findAll()
}
