package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.port.inbound.DeleteProductUseCase
import com.amazun.marketplace.product.domain.model.ProductId
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

/**
 * Inbound (driving) REST adapter for the delete-product use case.
 */
@RestController
@RequestMapping("/api/products")
class DeleteProductController(
	private val deleteProductUseCase: DeleteProductUseCase,
) {

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: Long) = deleteProductUseCase.deleteById(ProductId(id))
}
