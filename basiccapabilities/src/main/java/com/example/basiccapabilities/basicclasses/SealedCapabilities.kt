package com.example.basiccapabilities.basicclasses

/**
 * Sealed Classes - абстрактный класс, у него не может быть экземпляров, только у его наследников
 * */

sealed class SealedCapabilities{
    class Fire : SealedCapabilities() {
        fun fire() {
            println("Firing")
        }
    }
    object Water : SealedCapabilities() {
        fun water() {
            println("Watering")
        }
    }
}

//fun main(){
//    val fire = SealedCapabilities.Fire()
//    fire.fire()
//    SealedCapabilities.Water.water()
//    SealedCapabilities.Water
//}

sealed interface SealedInterfaceCapabilities{ //TODO: разобраться с sealed интерфейсами
    fun interfaceFun()
    fun interfaceFun2() {
        println("interfaceFun2")
    }

    class Fire : SealedInterfaceCapabilities {
        override fun interfaceFun() {
            println("Firing")
        }
    }

}

//fun main(){
//    println(SealedInterfaceCapabilities.Fire())
//    println(SealedInterfaceCapabilities.Fire())
//    SealedInterfaceCapabilities.Fire().interfaceFun()
//    SealedInterfaceCapabilities.Fire().interfaceFun2()
//}