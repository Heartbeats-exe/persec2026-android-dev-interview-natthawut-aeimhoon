fun main(args: Array<String> ){
    print("Please Enter 3 Number (ex. 10,20,30): ")
    val somethingInput = readLine()
    val numberList: MutableList<Int> = somethingInput!!.split(",").map { it.toInt() }.toMutableList()
    print("Enter Max: ")
    val max = readLine()!!.toInt()

    print(f(numberList, max))
}

fun f(numberList:MutableList<Int>, max:Int):MutableList<Int>{
    if(numberList.size == 0){
        return mutableListOf()
    }

    while(numberList.size < 3){
        numberList.add(0, 0) 
    }
    var collectingNumber:MutableList<Int> = mutableListOf()
    var count:Int = 0

    for(i in 0 until max){
        if(i <= numberList.size-1){
            collectingNumber.add(numberList[i])
        }
    }

    while(collectingNumber.size < max){
        collectingNumber.add(collectingNumber[count] + collectingNumber[count+1] + collectingNumber[count+2])
        count++
    }
    return collectingNumber

}