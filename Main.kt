

fun main() {
    
    
    while (true) {
        print("Enter miles-  ")
        val input = readLine()?.trim() ?: ""
        
        if (input.lowercase() == "q" || input.lowercase() == "quit") {
            println("Goodbye!")
            break
        }
        
        val miles = input.toDoubleOrNull()
        
        when {
            miles == null -> {
                println(" Invalid input. Please enter a valid number.\n")
            }
            miles <= 0 -> {
                println(" Please enter a positive number.\n")
            }
            else -> {
                val kilometers = miles * 1.609
                println(" %.2f miles = %.2f kilometers\n".format(miles, kilometers))
            }
        }
    }
}