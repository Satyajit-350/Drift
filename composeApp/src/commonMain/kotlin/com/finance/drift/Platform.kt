package com.finance.drift

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform