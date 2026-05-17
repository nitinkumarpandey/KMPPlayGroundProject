package com.nitin.kmpplaygroundproject

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform