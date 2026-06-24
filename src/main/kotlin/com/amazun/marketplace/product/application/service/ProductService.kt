package com.amazun.marketplace.product.application.service

import com.amazun.marketplace.product.application.port.inbound.CreateProductCommand
import com.amazun.marketplace.product.application.port.inbound.CreateProductUseCase
import com.amazun.marketplace.product.application.port.inbound.DeleteProductUseCase
import com.amazun.marketplace.product.application.port.inbound.GetProductUseCase
import com.amazun.marketplace.product.application.port.inbound.ListProductsUseCase
import com.amazun.marketplace.product.application.port.outbound.ProductRepository
import com.amazun.marketplace.product.domain.ProductNotFoundException
import com.amazun.marketplace.product.domain.model.Money
import com.amazun.marketplace.product.domain.model.Product
import com.amazun.marketplace.product.domain.model.ProductDescription
import com.amazun.marketplace.product.domain.model.ProductId
import com.amazun.marketplace.product.domain.model.ProductName
import com.amazun.marketplace.product.domain.model.Stock
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

/**
 * Application service that orchestrates the product use cases. It contains no
 * business rules itself — those live in the domain model — it only coordinates
 * the domain and the outbound persistence port within a transaction.
 */
@Service
@Transactional(readOnly = true)
class ProductService(
	private val productRepository: ProductRepository,
) : CreateProductUseCase, GetProductUseCase, ListProductsUseCase, DeleteProductUseCase {

	@Transactional
	override fun create(command: CreateProductCommand): Product {
		val product = Product.create(
			name = ProductName(command.name),
			description = ProductDescription(command.description),
			price = Money(command.price),
			stock = Stock(command.stock),
		)
		return productRepository.save(product)
	}

	override fun getById(id: ProductId): Product =
		productRepository.findById(id) ?: throw ProductNotFoundException(id)

	override fun listAll(): List<Product> = productRepository.findAll()

	@Transactional
	override fun deleteById(id: ProductId) {
		if (!productRepository.existsById(id)) {
			throw ProductNotFoundException(id)
		}
		productRepository.deleteById(id)
	}
}
