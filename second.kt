fun main() {
    print("Please Enter String (ex. TH19, SG20, TH2): ")
    val somthingInput = readLine()
    println(Sort(somthingInput!!.split(", ").toTypedArray()))
}

fun Sort(arr: Array<String>): List<String> {
    return arr.sortedWith(compareBy(
        { it.replace(Regex("\\d+"), "") },
        { it.replace(Regex("\\D+"), "").toIntOrNull() ?: 0 }
    ))
}

