package com.amazun.marketplace.common

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException::class)
	fun handleNotFound(ex: ResourceNotFoundException): ProblemDetail =
		ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.message ?: "Resource not found")

	/** Domain invariant violations (e.g. from value objects) surface as 400s. */
	@ExceptionHandler(IllegalArgumentException::class)
	fun handleIllegalArgument(ex: IllegalArgumentException): ProblemDetail =
		ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.message ?: "Invalid request")

	@ExceptionHandler(MethodArgumentNotValidException::class)
	fun handleValidation(ex: MethodArgumentNotValidException): ProblemDetail {
		val problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST)
		problem.title = "Validation failed"
		problem.setProperty(
			"errors",
			ex.bindingResult.fieldErrors.associate { it.field to (it.defaultMessage ?: "invalid") },
		)
		return problem
	}
}
