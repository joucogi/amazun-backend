package com.amazun.marketplace.product

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerTest(
	@Autowired val mockMvc: MockMvc,
) {

	@Test
	fun `creates and lists a product`() {
		val body = """
			{
			  "name": "Wireless Mouse",
			  "description": "Ergonomic 2.4GHz mouse",
			  "price": 29.99,
			  "stock": 120
			}
		""".trimIndent()

		mockMvc.post("/api/products") {
			contentType = MediaType.APPLICATION_JSON
			content = body
		}.andExpect {
			status { isCreated() }
			jsonPath("$.id") { exists() }
			jsonPath("$.name") { value("Wireless Mouse") }
		}

		mockMvc.get("/api/products").andExpect {
			status { isOk() }
			jsonPath("$.length()") { value(1) }
		}
	}

	@Test
	fun `rejects invalid product`() {
		val body = """
			{ "name": "", "description": "x", "price": -1, "stock": -5 }
		""".trimIndent()

		mockMvc.post("/api/products") {
			contentType = MediaType.APPLICATION_JSON
			content = body
		}.andExpect {
			status { isBadRequest() }
		}
	}
}
