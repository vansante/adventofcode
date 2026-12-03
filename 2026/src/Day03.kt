import java.util.function.Consumer

fun main() {
    fun solveI(input: String): Int {
        val g = Grid2D.parse(input.split("\n"))
        var squares = 0
        g.truePoints().forEach { it ->
            for (size in 1..g.w) {
                val corners = g.squareCornerPoints(it, size)
                if (corners.all { p -> g[p] }) squares++
            }
        }
        return squares
    }

    val testInput = readInput("Day03_test")
        .joinToString("\n")
        .split("\n\n")

    check(solveI(testInput[0]) == 1)
    check(solveI(testInput[1]) == 1)
    check(solveI(testInput[2]) == 1)
    check(solveI(testInput[3]) == 1)

    check(solveI(testInput[4]) == 2)
    check(solveI(testInput[5]) == 2)
    check(solveI(testInput[6]) == 2)
    check(solveI(testInput[7]) == 2)

    check(solveI(testInput[8]) == 5)
    check(solveI(testInput[9]) == 30)

    val input = readInput("Day03")
    solveI(input.joinToString("\n")).println()

    fun solveII(input: String): Int {
        val g = Grid2D.parse(input.split("\n"))
        var squares = 0
        g.truePoints().forEach { it ->
            for (size in 1..g.w) {
                g.squareRotatedCornerPoints(it, size).forEach {
                    corners -> if (corners.all { p -> g[p] }) squares++
                }
            }
        }
        return squares
    }

    check(solveII(testInput[10]) == 1)
    check(solveII(testInput[11]) == 1)
    check(solveII(testInput[12]) == 1)
    check(solveII(testInput[13]) == 1)

    check(solveII(testInput[14]) == 6)
    check(solveII(testInput[15]) == 6)

    check(solveII(testInput[16]) == 5)
    check(solveII(testInput[17]) == 196)

    solveII(input.joinToString("\n")).println()
}
