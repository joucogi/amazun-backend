package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.port.inbound.CreateProductUseCase
import com.amazun.marketplace.product.application.port.inbound.DeleteProductUseCase
import com.amazun.marketplace.product.application.port.inbound.GetProductUseCase
import com.amazun.marketplace.product.application.port.inbound.ListProductsUseCase
import com.amazun.marketplace.product.domain.model.ProductId
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.util.UriComponentsBuilder
import java.net.URI

/**
 * Inbound (driving) REST adapter. It depends only on the application's use-case
 * ports and translates between HTTP/DTOs and the application layer.
 */
@RestController
@RequestMapping("/api/products")
class ProductController(
	private val createProductUseCase: CreateProductUseCase,
	private val getProductUseCase: GetProductUseCase,
	private val listProductsUseCase: ListProductsUseCase,
	private val deleteProductUseCase: DeleteProductUseCase,
) {

	@GetMapping
	fun list(): List<ProductResponse> =
		listProductsUseCase.listAll().map(ProductResponse::from)

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long): ProductResponse =
		ProductResponse.from(getProductUseCase.getById(ProductId(id)))

	@PostMapping
	fun create(
		@Valid @RequestBody request: CreateProductRequest,
		uriBuilder: UriComponentsBuilder,
	): ResponseEntity<ProductResponse> {
		val response = ProductResponse.from(createProductUseCase.create(request.toCommand()))
		val location: URI = uriBuilder
			.path("/api/products/{id}")
			.buildAndExpand(response.id)
			.toUri()
		return ResponseEntity.created(location).body(response)
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = deleteProductUseCase.deleteById(ProductId(id))
}
