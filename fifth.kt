fun main(args: Array<String>) {
    print("Please Enter Number: ")
    val somethingInput = readLine() 
    
    println(numberSort(somethingInput!!))
}

fun numberSort(number: String): String{
    val numberList: MutableList<Int> = mutableListOf()

    for (i in 0 until number.length) {
        val num = number[i].toString().toInt()
            numberList.add(num)
        
    }

    numberList.sortDescending()
    var alreadySort:String = ""
    for (i in 0 until numberList.size) {
        alreadySort += numberList[i].toString()
    }

    return alreadySort
}