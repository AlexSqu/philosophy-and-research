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

sealed interface SealedInterfaceCapabilities{ //TODO: разобраться с sealed интерфейсами
    fun interfaceFun()
}



//fun main(){
//    val fire = SealedCapabilities.Fire()
//    fire.fire()
//    SealedCapabilities.Water.water()
//    SealedCapabilities.Water
//}