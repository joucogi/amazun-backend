package com.amazun.marketplace.product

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

@RestController
@RequestMapping("/api/products")
class ProductController(
	private val productService: ProductService,
) {

	@GetMapping
	fun list(): List<ProductResponse> = productService.findAll()

	@GetMapping("/{id}")
	fun get(@PathVariable id: Long): ProductResponse = productService.findById(id)

	@PostMapping
	fun create(
		@Valid @RequestBody request: CreateProductRequest,
		uriBuilder: UriComponentsBuilder,
	): ResponseEntity<ProductResponse> {
		val created = productService.create(request)
		val location: URI = uriBuilder
			.path("/api/products/{id}")
			.buildAndExpand(created.id)
			.toUri()
		return ResponseEntity.created(location).body(created)
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = productService.delete(id)
}
