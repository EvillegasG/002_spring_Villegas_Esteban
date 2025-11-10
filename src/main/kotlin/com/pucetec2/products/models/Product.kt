package com.pucetec2.products.models

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType

@Entity
data class Product(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id:Long = 0L,
    val name: String = "",
    val price: Double = 0.0,
)