fun main() {
    val colors = "roygbv".split("").filter { it.isNotEmpty() }

    fun canPrint(src: String, size: Int): Boolean {
        val win = src.substring(0, size).toMutableList()

        for (start in size until src.length step size) {
            for (i: Int in 0 until size) {
                if (start + i >= src.length) {
                    break
                }
                if (src[start+i] != '?') {
                    if (win[i] == '?') {
                        win[i] = src[start+i]
                        continue
                    }
                    if (win[i] != src[start+i]) {
                        return false
                    }
                }
            }
        }
        return true
    }

    fun solveI(input: List<String>): Int {
        var total = 0

        input.forEach { code ->
            val idx = code.indices.first {
                canPrint(code, it + 1)
            }
            total += idx + 1
        }

        return total
    }

    val testInput = readInput("Day04_test")
        .joinToString("\n")
        .split("\n\n")

    val test1 = testInput[0].split("\n").filter { it.isNotEmpty() }
    check(solveI(test1) == 16)

    val input = readInput("Day04")
    solveI(input).println()

    fun solveII(input: List<String>): Int {
        return solveI(listOf(
            input.joinToString("")
        ))
    }

    val test2 = testInput[1].split("\n").filter { it.isNotEmpty() }
    check(solveII(test2) == 16)

    solveII(input).println()
}
