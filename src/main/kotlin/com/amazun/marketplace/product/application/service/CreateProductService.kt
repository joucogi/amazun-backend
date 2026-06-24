package com.amazun.marketplace.product.application.service

import com.amazun.marketplace.product.application.port.inbound.CreateProductCommand
import com.amazun.marketplace.product.application.port.inbound.CreateProductUseCase
import com.amazun.marketplace.product.application.port.outbound.ProductRepository
import com.amazun.marketplace.product.domain.model.Money
import com.amazun.marketplace.product.domain.model.Product
import com.amazun.marketplace.product.domain.model.ProductDescription
import com.amazun.marketplace.product.domain.model.ProductName
import com.amazun.marketplace.product.domain.model.Stock
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

/**
 * Application service for the create-product use case. It owns no business
 * rules — those live in the domain model — it only builds the aggregate from
 * the command and persists it through the outbound port within a transaction.
 */
@Service
class CreateProductService(
	private val productRepository: ProductRepository,
) : CreateProductUseCase {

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
}
