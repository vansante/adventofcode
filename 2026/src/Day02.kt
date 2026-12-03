import java.util.function.Consumer

fun main() {
    val order = "roygbv".split("").filter { it.isNotEmpty() }

    fun solveI(input: String): Int {
        val prog = input.split("").filter { it.isNotEmpty() }
        var curIdx = 0
        var dist = 0

        prog.forEach { nxt ->
            val idx = order.indexOf(nxt)
            if (idx <= curIdx) {
                dist += order.size - curIdx + idx
            } else {
                dist += idx - curIdx
            }
            curIdx = idx
        }

        return dist
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day02_test")
    check(solveI(testInput[0]) == 11)
    check(solveI(testInput[1]) == 30)
    check(solveI(testInput[2]) == 35)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    solveI(input[0]).println()

    fun solveII(input: String): Int {
        val prog = input
            .split("")
            .filter { it.isNotEmpty() }
            .sortedBy { if (it == "r") -100 else -order.indexOf(it) }

        return solveI(prog.joinToString(""))
    }

    check(solveII(testInput[3]) == 32)
    check(solveII(testInput[4]) == 33)
    check(solveII(testInput[5]) == 55)
    check(solveII(testInput[6]) == 103)

    solveII(input[0]).println()
}
