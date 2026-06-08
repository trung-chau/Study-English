package com.okuloj.baseandroid.core.logging

class NoOpAppLogger : AppLogger {
    override fun debug(tag: String, message: String) = Unit

    override fun error(tag: String, message: String, throwable: Throwable?) = Unit
}
