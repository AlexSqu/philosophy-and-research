package com.example.basiccapabilities.basicclasses

/**
 * object не может иметь конструктор
 * init блок допускается
 * */

object ObjectCapabilities{
    private var firstState: Int = 1
    fun getFirstState(): Int{
        return firstState
    }
    fun incrementFirstState(){
        firstState++
    }
}


//fun main(){
//    ObjectCapabilities.incrementFirstState()
//    println(ObjectCapabilities.getFirstState())
//}