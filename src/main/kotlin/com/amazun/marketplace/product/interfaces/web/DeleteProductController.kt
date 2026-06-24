package com.amazun.marketplace.product.interfaces.web

import com.amazun.marketplace.product.application.service.DeleteProductService
import com.amazun.marketplace.product.domain.model.ProductId
import java.util.UUID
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
	private val deleteProductService: DeleteProductService,
) {

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	fun delete(@PathVariable id: UUID) = deleteProductService.deleteById(ProductId(id))
}
