fun main(args: Array<String>) {
    print("Please Enter Key Word (Ex. th): ")
val somthingInput = readLine() ?: ""
    print("Please Enter Word (Ex. Mother, Think, Worthy, Apple, Android): ")
    val somthingInput2 = readLine()
    print("Please Enter Max: ")
    val somthingInput3 = readLine()!!.toInt()
    val body = somthingInput2!!.split(", ").toTypedArray()
    autocomplete(somthingInput, body, somthingInput3)
}

fun autocomplete(search: String, body: Array<String>, max: Int) {
    val filtered = body.filter { it.contains(search, ignoreCase = true) }

    val startsWith = filtered.filter { it.startsWith(search, ignoreCase = true) }
    val endsWith = filtered.filter { it.endsWith(search, ignoreCase = true) }
    val middle = filtered.filter {
        !it.startsWith(search, ignoreCase = true) && !it.endsWith(search, ignoreCase = true)
    }

    val result = (startsWith + middle + endsWith).distinct()
    print(result.take(max))
}
