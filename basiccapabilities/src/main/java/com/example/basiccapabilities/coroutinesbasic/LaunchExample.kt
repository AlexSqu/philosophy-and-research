package com.example.basiccapabilities.coroutinesbasic

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

suspend fun main() {
    testlaunch()
}


suspend fun testlaunch() = coroutineScope {
    repeat(50_000) { i ->
        launch {
            delay(100.milliseconds)
            if (i % 10 == 0) print("$i") else print(".")
        }
    }
    println("Waiting for the dots to appear!")
}

