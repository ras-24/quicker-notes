package com.riyando.quickernotes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform