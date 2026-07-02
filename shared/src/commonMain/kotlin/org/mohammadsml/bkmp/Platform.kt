package org.mohammadsml.bkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform