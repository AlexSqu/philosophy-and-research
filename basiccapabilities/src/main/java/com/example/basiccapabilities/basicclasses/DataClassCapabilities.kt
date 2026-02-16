package com.example.basiccapabilities.basicclasses

/**
 * Необходимо обратить внимание, что при copy() происходит поверхностное копирование и сложные типы копируются только по ссылке.
 * Простые же типы можно копировать и изменять, так как объекты становятся разными
 * */

data class DataCapabilities(val name: String = "John", var height: Int = 6){  // добавляется в componentN
    val age: Int = 5 // не добавляется в componentN
}

data object DataClassCapabilities //TODO разобраться с data object

//fun main(){
//    val p1 = DataCapabilities("Tom", height = 1)
//    val p2 = p1.copy(name = "Bob")
//    p2.height = 3
//    println(p1)
//    println(p2)
//}