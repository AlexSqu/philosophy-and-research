package com.example.basiccapabilities.delegates

import kotlin.reflect.KProperty

class Example {
    var firstProp: String by Formatter()
    var secondProp: String by Formatter()
}

class Formatter {
    private var value: String = ""

    operator fun getValue(thisRef: Any?, property: KProperty<*>): String {
        return value
    }

    operator fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
        this.value = value.replace(Regex("[aeiouAEIOU]"), "").uppercase()
    }
}

fun main(){
    val example = Example()
    example.firstProp = "hello"
    example.secondProp = "world"
    println(example.firstProp)
    println(example.secondProp)
}
