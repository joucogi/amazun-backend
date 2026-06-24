package com.amazun.marketplace.product.application.service

import com.amazun.marketplace.product.application.port.inbound.DeleteProductUseCase
import com.amazun.marketplace.product.application.port.outbound.ProductRepository
import com.amazun.marketplace.product.domain.ProductNotFoundException
import com.amazun.marketplace.product.domain.model.ProductId
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

/**
 * Application service for the delete-product use case.
 */
@Service
class DeleteProductService(
	private val productRepository: ProductRepository,
) : DeleteProductUseCase {

	@Transactional
	override fun deleteById(id: ProductId) {
		if (!productRepository.existsById(id)) {
			throw ProductNotFoundException(id)
		}
		productRepository.deleteById(id)
	}
}
