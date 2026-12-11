enum class Day11Condition {
    NONE, SMALLER, GREATER
}

fun main() {
    class Instruction(val add: Boolean, val x: Long, val condition: Day11Condition, val condY: Long) {
        fun run(acc: Long): Long {
            val cond = when (condition) {
                Day11Condition.GREATER -> acc > condY
                Day11Condition.SMALLER -> acc < condY
                Day11Condition.NONE -> true
            }
            if (!cond) {
                return acc
            }

            if (add) {
                return acc + x
            }
            return x - acc
        }
    }

    fun parse(input: List<String>): List<Instruction> {
        return input
            .map { line ->
                val parts = line
                    .substringAfter("acc = ")
                    .split(" ")

                var add = false
                var x = 0L
                var cond = Day11Condition.NONE
                var y = 0L

                if (parts[0] == "acc" && parts[1] == "+") {
                    add = true
                    x = parts[2].toLong()
                } else if (parts[1] == "-" && parts[2] == "acc") {
                    x = parts[0].toLong()
                }

                if (parts.size > 3 && parts[3] == "if") {
                    if (parts[5] == "<") {
                        cond = Day11Condition.SMALLER
                    } else if (parts[5] == ">") {
                        cond = Day11Condition.GREATER
                    } else {
                        error("invalid comparison")
                    }

                    y = parts[6].toLong()
                }

                Instruction(add, x, cond, y)
            }
    }

    fun solveI(input: List<String>, start: Long): Long {
        val inst = parse(input)

        var acc = start
        inst.forEach {
            acc = it.run(acc)
        }

        return acc
    }

    val testInput = readInput("Day11_test")
    val test = solveI(testInput, 2026)
    check(solveI(testInput, 2026) == 3545L)

    val input = readInput("Day11")
    solveI(input, 2026).println()

//    fun solveII(input: List<String>): Long {
//       return 0
//    }
//
//    check(solveII(testInputs[0]) == 662985L)
//    check(solveII(testInputs[2]) == 2663193L)
//    solveII(input).println()
}
