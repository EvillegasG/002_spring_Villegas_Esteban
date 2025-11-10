package com.pucetec2.products.controller

import com.pucetec2.products.services.ProductService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/products")
class ProductController(
    private val productService: ProductService
) {

    @PostMapping
    fun save(@RequestBody product: Product): Product? {
        return productService.save(product)
    }

    @GetMapping
    fun findAll(): List<Product> {
        return productService.findAll()
    }
}