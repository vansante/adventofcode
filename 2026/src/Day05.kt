fun main() {
    fun pressButton(lbl: String, num: Int): Int {
        if (lbl == "oct") {
            return Integer.toOctalString(num).toInt()
        }
        if (lbl == "bksp") {
            return num / 10;
        }
        if (lbl.startsWith("*")) {
            return num * Integer.parseInt(lbl.substring(1))
        }
        if (lbl.startsWith("/")) {
            return num / Integer.parseInt(lbl.substring(1))
        }
        if (lbl.contains("->")) {
            val nwNum = num
                .toString()
                .replace(
                    lbl.substringBefore("->"),
                    lbl.substringAfter("->"),
                )
            return Integer.parseInt(nwNum)
        }
        return Integer.parseInt( num.toString() + lbl)
    }

    check(pressButton("3", 0) == 3)
    check(pressButton("3", 3) == 33)

    check(pressButton("*11", 0) == 0)
    check(pressButton("*11", 123) == 1353)

    check(pressButton("/7", 118) == 16)
    check(pressButton("/7", 16) == 2)

    check(pressButton("1->8", 101) == 808)
    check(pressButton("0->8", 0) == 8)

    check(pressButton("oct", 123) == 173)
    check(pressButton("oct", 173) == 255)

    check(pressButton("bksp", 26) == 2)
    check(pressButton("bksp", 2) == 0)

    fun parseButtons(input: String): List<String> {
        return input
            .split("[")
            .map {
                it.substringBefore("]")
            }
            .filter { it.isNotEmpty() }
    }

    fun pressButtonsI(buttons: List<String>, num: Int, presses: Int, numbers: HashMap<Int, Boolean>) {
        buttons.forEach {
            val nwNum = pressButton(it, num)
            numbers[nwNum] = true
            if (presses > 1) {
                pressButtonsI(buttons, nwNum, presses - 1, numbers)
            }
        }
    }

    fun solveI(input: List<String>): Int {
        val buttons = parseButtons(input[0])
        val numbers = HashMap<Int, Boolean>()
        pressButtonsI(buttons, 0, 3, numbers)

        return numbers.keys.sum()
    }

    val testInput = readInput("Day05_test")
    check(solveI(testInput) == 4268)

    val input = readInput("Day05")
    solveI(input).println()

    fun pressButtonsII(buttons: List<String>, num: Int, numbers: HashMap<Int, Boolean>) {
        buttons.forEach {
            val nwNum = pressButton(it, num)

            if (nwNum <= 9999 && !numbers.getOrDefault(nwNum, false)) {
                numbers[nwNum] = true
                pressButtonsII(buttons, nwNum, numbers)
            }
        }
    }

    fun solveII(input: List<String>): Int {
        val buttons = parseButtons(input[0])
        val numbers = HashMap<Int, Boolean>()
        pressButtonsII(buttons, 0, numbers)

        return numbers.keys.sum()
    }

    val num = solveII(testInput)
    check(solveII(testInput) == 35332647)

    solveII(input).println()
}
