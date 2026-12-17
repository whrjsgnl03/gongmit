package com.example.gongmitkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform