import kotlin.math.sqrt

fun main() {
    class Connections(val top: Boolean, val rgt: Boolean, val btm: Boolean, val lft: Boolean) {
        fun obstructed(): Boolean {
            return !top && !rgt && !btm && !lft
        }
    }
    class Tile(val damaged: Boolean, val cost: Int, val conns: Connections, val char: Char) {
        override fun toString(): String {
            return char.toString()
        }
    }

    val obstruction = Tile(false, 0, Connections(top = false, rgt = false, btm = false, lft = false), '#')

    fun parseTile(c: Char): Tile = when (c) {
        '#' -> obstruction
        // Damaged: a trace belongs here, but its shape is unknown, so no connections yet.
        '.' -> Tile(true, 0, Connections(top = false, rgt = false, btm = false, lft = false), c)
        '|' -> Tile(false, 2, Connections(top = true, rgt = false, btm = true, lft = false), c)
        '-' -> Tile(false, 3, Connections(top = false, rgt = true, btm = false, lft = true), c)
        'F' -> Tile(false, 5, Connections(top = false, rgt = true, btm = true, lft = false), c)
        '7' -> Tile(false, 7, Connections(top = false, rgt = false, btm = true, lft = true), c)
        'L' -> Tile(false, 11, Connections(top = true, rgt = true, btm = false, lft = false), c)
        'J' -> Tile(false, 13, Connections(top = true, rgt = false, btm = false, lft = true), c)
        else -> error("Unknown tile '$c'")
    }

    fun replaceDamage(grid: Grid2D<Tile>): Int {
        var replaced = 0
        grid
            .pointsWhere { it.damaged }
            .forEach { p ->
                val dmg = listOf<Boolean>(
                    grid[p.top()].damaged,
                    grid[p.right()].damaged,
                    grid[p.bottom()].damaged,
                    grid[p.left()].damaged,
                )

                val con = listOf<Boolean>(
                    grid[p.top()].conns.btm,
                    grid[p.right()].conns.lft,
                    grid[p.bottom()].conns.top,
                    grid[p.left()].conns.rgt,
                )

                if (dmg.count { it } == 1 && con.count { it } == 1) {
                    val combined = dmg
                        .mapIndexed { idx, dmg ->
                            dmg || con[idx]
                        }

                    when {
                        combined[0] && combined[1] -> grid[p] = parseTile('L')
                        combined[0] && combined[2] -> grid[p] = parseTile('|')
                        combined[0] && combined[3] -> grid[p] = parseTile('J')

                        combined[1] && combined[2] -> grid[p] = parseTile('F')
                        combined[1] && combined[3] -> grid[p] = parseTile('-')

                        combined[2] && combined[3] -> grid[p] = parseTile('7')
                    }
                    replaced++
                } else if (con.count { it } == 2) {
                    when {
                        con[0] && con[1] -> grid[p] = parseTile('L')
                        con[0] && con[2] -> grid[p] = parseTile('|')
                        con[0] && con[3] -> grid[p] = parseTile('J')

                        con[1] && con[2] -> grid[p] = parseTile('F')
                        con[1] && con[3] -> grid[p] = parseTile('-')

                        con[2] && con[3] -> grid[p] = parseTile('7')
                    }
                    replaced++
                } else if (dmg.count { it } == 2) {
                    when {
                        !dmg[0] && !con[0] && !dmg[1] && !con[1] -> {
                            grid[p] = parseTile('7')
                            replaced++
                        }
                        !dmg[0] && !con[0] && !dmg[2] && !con[2] -> {
                            grid[p] = parseTile('-')
                            replaced++
                        }
                        !dmg[0] && !con[0] && !dmg[3] && !con[3] -> {
                            grid[p] = parseTile('F')
                            replaced++
                        }

                        !dmg[1] && !con[1] && !dmg[2] && !con[2] -> {
                            grid[p] = parseTile('J')
                            replaced++
                        }
                        !dmg[1] && !con[1] && !dmg[3] && !con[3] -> {
                            grid[p] = parseTile('|')
                            replaced++
                        }

                        !dmg[2] && !con[2] && !dmg[3] && !con[3] -> {
                            grid[p] = parseTile('L')
                            replaced++
                        }
                    }
                }
            }
        return replaced
    }

    fun solveI(input: List<String>): Long {
        val grid = Grid2D.parse(input, obstruction, transform = ::parseTile)

        var replaced = 1
        while (replaced > 0) {
            replaced = replaceDamage(grid)
        }

//        grid.render().println()

        return grid
            .points()
            .sumOf {
                p -> grid[p].cost.toLong() * (1L + p.y + p.x * 1000L)
            }
    }

    val testInput = readInput("Day09_test")
    val testInputs = testInput
        .joinToString("\n")
        .split("\n\n")
        .map { it -> it.split("\n") }

    val test = solveI(testInputs[0])
    check(solveI(testInputs[0]) == 290521L)
    check(solveI(testInputs[1]) == 50104L)
    check(solveI(testInputs[2]) == 1853455L)
    check(solveI(testInputs[3]) == 1853455L)

    val input = readInput("Day09")
    solveI(input).println()

    fun solveII(input: List<String>): Long {
       return 0
    }

    check(solveII(testInputs[0]) == 662985L)
    check(solveII(testInputs[2]) == 2663193L)
    solveII(input).println()
}
