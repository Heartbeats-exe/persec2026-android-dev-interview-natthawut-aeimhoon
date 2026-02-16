fun main(args: Array<String>) {
    print("Please Enter String: ")
    val somthingInput = readLine()

    var crr: Boolean = true

    if (somthingInput != null) {
        for (i in 0 until somthingInput.length-1) {

            if (somthingInput[i] == '(') {
                if (somthingInput[somthingInput.length - 1 - i] == ')') {
                    crr = true
                } else {
                    crr = false
                    break
                }

            } else if (somthingInput[i] == '{') {
                if (somthingInput[somthingInput.length - 1 - i] == '}') {
                    crr = true
                } else {
                    crr = false
                    break
                }

            } else if (somthingInput[i] == '[') {
                if (somthingInput[somthingInput.length - 1 - i] == ']') {
                    crr = true
                } else {
                    crr = false
                    break
                }
            }
        }
    }

    println("\"$somthingInput\" ==> $crr")
}
