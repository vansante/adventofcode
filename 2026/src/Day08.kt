import kotlin.math.sqrt

fun main() {
    fun parse(input: List<String>): Pair<String, Pair<Int, Int>> {
        return Pair(
            input[0].substringAfter("Seed: "),
            Pair(
                input[1].substringAfter("start: ").toInt(),
                input[2].substringAfter("length: ").toInt(),
            )
        )
    }

    fun step(seed: String, step: Int): String {
        return seed + seed.substring(step - 1, step - 1 + step).reversed()
    }

    fun solveI(input: List<String>): String {
        val vals = parse(input)

        var pass = vals.first
        var i = 1
        while (pass.length < vals.second.first + vals.second.second) {
            pass = step(pass, i)
            i++
        }
        return pass.substring(vals.second.first - 1, vals.second.first + vals.second.second - 1)
    }

    val testInput = readInput("Day08_test")
    check(solveI(testInput) == "dceacbed")

    val input = readInput("Day08")
    solveI(input).println()

    fun character(seed: String, position: Long): Char {
        var p = position
        while (p >= seed.length) {
            // remove the seed, find the step and the offset in that step...
            val offset = p - seed.length
            // step i(i-1)/2 <= d, quadratic formula...
            val i = ((1 + sqrt(1.0 + 8.0 * offset)) / 2.0).toLong()
            // offset in the step (left to right)...
            val stepOffset = offset - (i * (i - 1) / 2)
            // indexes i-1 to 2i-2, reversed k becomes 2i-2-k...
            p = 2 * i - 2 - stepOffset
        }
        return seed[p.toInt()]
    }

    fun solveII(input: List<String>): String {
        val vals = parse(input)

        val start = vals.second.first + 100000000000000 - 1
        val end = start + vals.second.second - 1

        val pass = StringBuilder()
        for (i in start..end) {
            pass.append(character(vals.first, i))
        }

        return pass.toString()
    }

    check(solveII(testInput) == "edebcaac")
    solveII(input).println()
}
