package day2

val waypoints = sequence {
    while (true) yieldAll("roygbv".toList())
}

fun travel(waypoints: Sequence<Char>, inputProgram: String, debug: Boolean = false): Int {
    val program = inputProgram.toList()

    var idx = 0
    for (instruction in program) {
        idx += waypoints.drop(idx + 1).indexOf(instruction) + 1

        if(debug) {
            println(waypoints.take(20).joinToString(separator = ""))
            println(" ".repeat((idx - 1).coerceAtLeast(0)) + "^" )
            println()
        }
    }
    return idx
}

fun travelFurther(waypoints: Sequence<Char>, inputProgram: String): Int {
    var program = inputProgram.toList()

    var idx = 0
    while (program.isNotEmpty()) {
        val availableInstructions = program.toSet()

        val furthestTravellingInstruction = availableInstructions
            .maxBy { travel(waypoints.drop(idx), it.toString()) }

        program = program - furthestTravellingInstruction
        idx += travel(waypoints.drop(idx), furthestTravellingInstruction.toString())
    }

    return idx
}
