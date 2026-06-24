package com.amazun.marketplace.product

import com.amazun.marketplace.common.ResourceNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class ProductService(
	private val productRepository: ProductRepository,
) {

	fun findAll(): List<ProductResponse> =
		productRepository.findAll().map(ProductResponse::from)

	fun findById(id: Long): ProductResponse =
		ProductResponse.from(getOrThrow(id))

	@Transactional
	fun create(request: CreateProductRequest): ProductResponse {
		val product = Product(
			name = request.name,
			description = request.description,
			price = request.price,
			stock = request.stock,
		)
		return ProductResponse.from(productRepository.save(product))
	}

	@Transactional
	fun delete(id: Long) {
		val product = getOrThrow(id)
		productRepository.delete(product)
	}

	private fun getOrThrow(id: Long): Product =
		productRepository.findByIdOrNull(id)
			?: throw ResourceNotFoundException("Product $id not found")
}
