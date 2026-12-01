import java.util.function.Consumer

fun main() {
    fun solve(input: List<String>, reverse: Boolean): Int {
        val freq = HashMap<Int, Int>()

        input
            .map { it.toInt() }
            .forEach({
                num -> freq[num] = freq.getOrDefault(num, 0) + 1
            })

        var freqNums = freq.toList()
            .sortedBy { (key, value) -> value }

        if (reverse) {
            freqNums = freqNums.reversed()
        }

        return freqNums[0].first * freqNums[1].first * freqNums[2].first
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(solve(testInput, true) == 186276)
    check(solve(testInput, false) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    solve(input, true).println()
    solve(input, false).println()
}
