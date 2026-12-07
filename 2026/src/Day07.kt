enum class D07Position {
    AT, FROM, BETWEEN
}

fun main() {
    class Location(
        val id: String,
        val position: D07Position,
        val from: Pair<String, Point2D>?,
        val between: Pair<String, String>?,
        var c: Point2D?,
    ) {
        fun isResolved(): Boolean {
            return c != null
        }
        fun tryResolve(all: Map<String, Location>): Boolean {
            if (isResolved()) {
                return false
            }

            when (position) {
                D07Position.AT -> {
                    error("Logic error")
                }
                D07Position.BETWEEN -> {
                    val first = all[between!!.first] ?: return false
                    val second = all[between.second] ?: return false
                    if (!first.isResolved() || !second.isResolved()) {
                        return false
                    }

                    c = first.c!!.midpoint(second.c!!)
                }
                D07Position.FROM -> {
                    val location = all[from!!.first] ?: return false
                    if (!location.isResolved()) {
                        return false
                    }

                    c = location.c!! + from.second
                }
            }
            return c != null
        }
    }

    fun position(input: String): D07Position {
        if (input.contains("is at")) {
            return D07Position.AT
        }
        if (input.contains(" from ")) {
            return D07Position.FROM
        }
        return D07Position.BETWEEN
    }

    fun parse(input: List<String>): Map<String, Location> {
        return input
            .map { line ->
                val id = line.substringBefore(" is")
                val substr = line.substringAfter(" is ")
                val position = position(line)
                var c: Point2D? = null
                var between: Pair<String, String>? = null
                var from: Pair<String, Point2D>? = null
                when (position) {
                    D07Position.AT -> {
                        val coords = substr
                            .substringAfter("at ")
                            .split(",")
                            .map { it.toInt() }
                        c = Point2D(coords.get(0), coords.get(1))
                    }
                    D07Position.BETWEEN -> {
                        val labels = substr
                            .substringAfter("between ")
                            .split(" and ")
                        between = Pair(labels.get(0), labels.get(1))
                    }
                    D07Position.FROM -> {
                        val coords = substr
                            .substringBefore(" from ")
                            .split(",")
                            .map { it.toInt() }
                        val label = substr.substringAfter(" from ")
                        from = Pair(label, Point2D(coords.get(0), coords.get(1)))
                    }
                }

                Location(id, position, from, between, c)
            }
            .associateBy { it.id }
    }

    fun solve(input: List<String>, label: String): String {
        val locations = parse(input)

        var resolved = 1
        while(resolved > 0) {
            resolved = 0
            locations.forEach {
                id, loc -> if (loc.tryResolve(locations)) resolved++
            }
        }

        val shovel = locations[label]?.c ?: error("$label could not be resolved")
        return "${shovel.x},${shovel.y}"
    }

    val testInput = readInput("Day07_test")
    check(solve(testInput, "SHOVEL") == "10185,13797")

    val input = readInput("Day07")
    solve(input, "SHOVEL").println()

    solve(input, "X").println()
}
