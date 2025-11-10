package com.pucetec2.products.services

import com.pucetec2.products.repositories.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(
    private val productRepository: ProductRepository
) {

    fun save(product: Product): Product? {
        // primero buscamos si existe el producto con ese nombre
        // luego si no existe lo guardamos
        // si existe, retornamos null
        val name = product.name
        val existingProduct = productRepository.findByName(name)
        return if (existingProduct == null) {
            productRepository.save(product)
            product
        } else {
            null
        }
    }

    fun findAll(): List<Product> = productRepository.findAll()
}