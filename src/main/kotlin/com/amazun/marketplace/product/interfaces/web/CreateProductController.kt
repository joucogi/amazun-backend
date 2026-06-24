package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.port.inbound.CreateProductUseCase
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.util.UriComponentsBuilder
import java.net.URI

/**
 * Inbound (driving) REST adapter for the create-product use case. It depends
 * only on the application's use-case port and translates between HTTP/DTOs and
 * the application layer.
 */
@RestController
@RequestMapping("/api/products")
class CreateProductController(
	private val createProductUseCase: CreateProductUseCase,
) {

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
}
