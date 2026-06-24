package com.amazun.marketplace.product.application.service

import com.amazun.marketplace.product.application.port.inbound.GetProductUseCase
import com.amazun.marketplace.product.application.port.outbound.ProductRepository
import com.amazun.marketplace.product.domain.ProductNotFoundException
import com.amazun.marketplace.product.domain.model.Product
import com.amazun.marketplace.product.domain.model.ProductId
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

/**
 * Application service for the get-product use case.
 */
@Service
@Transactional(readOnly = true)
class GetProductService(
	private val productRepository: ProductRepository,
) : GetProductUseCase {

	override fun getById(id: ProductId): Product =
		productRepository.findById(id) ?: throw ProductNotFoundException(id)
}
