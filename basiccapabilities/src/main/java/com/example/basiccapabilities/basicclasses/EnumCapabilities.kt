package com.example.basiccapabilities.basicclasses

/** нельзя наследоваться от других классов, только от интерфейсов
 *
 * Один тип данных */

interface Information{
    fun getInformation(): String {
        return "Информация"
    }
}

enum class EnumWithInterface : Information{
    NORTH {
        override fun getInformation(): String {
            return "Север"
        }
    },
    SOUTH {
        // getInformation здесь можно и не переопределять
    }
}

enum class EnumCapabilitiesString { // простое перечичление
    NORTH,
    SOUTH,
    WEST,
    EAST,
}

enum class EnumCapabilitiesFun {

    PLUS {
       override fun sum(x: Int, y: Int) = x + y
    },
    MINUS{
        override fun sum(x: Int, y: Int) = x - y
    };

    abstract fun sum(x: Int, y: Int): Int // обязательно нужно если необходима какая-то реализация
    /* Причина в том, что каждый объект транслируется в анонимный подкласс, поэтому надо делать общий absract метод
    * либо должен быть open метод, если нужна какая-то общая реализация с возможностью переопределения */
}

//fun main(){
//    println(EnumCapabilitiesFun.PLUS.sum(1, 2))
//    println(EnumWithInterface.SOUTH.getInformation())
//}


