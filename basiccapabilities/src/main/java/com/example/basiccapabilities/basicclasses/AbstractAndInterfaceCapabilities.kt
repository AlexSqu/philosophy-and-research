package com.example.basiccapabilities.basicclasses

interface Drawable{
    fun draw(figure: String): String{
        return "Figure: $figure"
    }
    fun clean(): String
}

abstract class AbstractClassCapabilities {
    abstract fun abstractFun()
    open fun openFun() {println("open fun")}
    fun concreteFun() {}
}

class AbstractAndInterfaceCapabilities: AbstractClassCapabilities(), Drawable{
    override fun abstractFun() {
        TODO("Not yet implemented")
    }

    override fun clean(): String {
        TODO("Not yet implemented")
    }

    override fun draw(figure: String): String{
        return "hi"
    }

}
