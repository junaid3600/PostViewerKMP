package com.cl.postviewerkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform