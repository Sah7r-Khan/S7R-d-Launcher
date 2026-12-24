package com.example.s7r_d_launcher

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
