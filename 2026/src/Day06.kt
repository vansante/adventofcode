import kotlin.collections.emptySet

fun main() {
    class Light(val id: Int, var others: MutableSet<Int>)

    fun parse(input: List<String>): MutableMap<Int, Light> {
        return input
            .map { line ->
                Light(
                    line.substringBefore("-").toInt(),
                    line
                        .substringAfter("-")
                        .split(",")
                        .map { it.toInt() }
                        .toHashSet()
                )
            }
            .associateByTo(mutableMapOf()) { it.id }
    }

    fun connect(lights: MutableMap<Int, Light>) {
        // Snapshot all (from, to) edges first, so we never modify a collection we're iterating.
        val edges = lights.values.flatMap { light -> light.others.map { light.id to it } }

        for ((from, to) in edges) {
            lights.getOrPut(to) { Light(to, hashSetOf()) }.others.add(from)
        }
    }

    fun removeEdges(lights: MutableMap<Int, Light>): MutableMap<Int, Light> {
        val edges = lights.values
            .filter { light -> light.others.size < 4 }
            .map { light -> light.id}
            .toHashSet()

        val filtered = lights
            .filter { entry -> !edges.contains(entry.key) }
            .toMutableMap()

        filtered.values.forEach {
            light -> light.others = light.others.filter { !edges.contains(it) }.toHashSet()
        }

        return filtered
    }

    fun solveI(input: List<String>): Int {
        var lights = parse(input)
        connect(lights)

        while (lights.size > 1) {
            lights = removeEdges(lights)
        }

        return lights.values.single().id
    }

    val testInput = readInput("Day06_test")
    check(solveI(testInput) == 6)

    val input = readInput("Day06")
    solveI(input).println()

    val testCoords: Map<Int, Point2D> = mapOf(
        Pair(1, Point2D(11,20)),
        Pair(2, Point2D(10,22)),
        Pair(3, Point2D(12,20)),
    )

    val coords: Map<Int, Point2D> = mapOf(
        Pair(1, Point2D(47,30)),
        Pair(2, Point2D(29,59)),
        Pair(3, Point2D(56,35)),
    )

    fun solveII(input: List<String>, coords: Map<Int, Point2D>): String {
        var lights = parse(input)
        connect(lights)

        return ""
    }

    check(solveII(testInput, testCoords) == "12,22")

    solveII(input, coords).println()
}
