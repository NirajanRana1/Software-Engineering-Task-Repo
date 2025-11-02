package com.nxt.ai37a

fun main(){
    print("Hi I am new")
    println("Yes")
    println("Thanks")
    var name : String ="Jack"
    val terms: Boolean=false
    val weight:Double=0.0
    val age:Int=16
    var ages= arrayOf(20,21,22,23,24,25,26)
    println(ages)

//    var newlist=ArrayList<Int>()
//    newlist.add(1)
//    newlist.add(2)
//    newlist.add(3)
//    newlist.add(4)
    var newlist=arrayListOf(1,2,3,4)
    println(newlist)
    newlist.removeAt(2)
    println(newlist)
    var list=listOf("one","two","three","four")
    println(list)

    fun addNum(num1:int,num2:int):int{
        var sum=0
        sum=num1+num2
        return sum
    }
    var result =0
    result=addNum(3,5);
    println(result)

}