data class Point2D(val x: Int, val y: Int) {
    fun add(p: Point2D): Point2D = Point2D(x + p.x, y + p.y)

    operator fun plus(p: Point2D): Point2D = add(p)

    fun midpoint(p: Point2D): Point2D? {
        val sx = x + p.x
        val sy = y + p.y
        return if (sx % 2 == 0 && sy % 2 == 0) Point2D(sx / 2, sy / 2) else null
    }

    // y grows downwards (row index), so "top" is y - 1.
    fun top(): Point2D = Point2D(x, y - 1)

    fun bottom(): Point2D = Point2D(x, y + 1)

    fun left(): Point2D = Point2D(x - 1, y)

    fun right(): Point2D = Point2D(x + 1, y)

    fun neighbors4(): List<Point2D> = DIRS_4.map { this + it }

    fun neighbors8(): List<Point2D> = DIRS_8.map { this + it }

    companion object {
        val DIRS_4 = listOf(Point2D(0, -1), Point2D(1, 0), Point2D(0, 1), Point2D(-1, 0))
        val DIRS_8 = DIRS_4 + listOf(Point2D(1, -1), Point2D(1, 1), Point2D(-1, 1), Point2D(-1, -1))
    }
}

class Grid2D<T>(val w: Int, val h: Int, private val outside: T, init: (Point2D) -> T = { outside }) {
    private val g: List<MutableList<T>> = List(h) { y -> MutableList(w) { x -> init(Point2D(x, y)) } }

    fun inBounds(p: Point2D): Boolean = p.x in 0 until w && p.y in 0 until h

    operator fun get(p: Point2D): T = if (inBounds(p)) g[p.y][p.x] else outside

    operator fun get(x: Int, y: Int): T = get(Point2D(x, y))

    operator fun set(p: Point2D, value: T) {
        require(inBounds(p)) { "$p is outside the ${w}x$h grid" }
        g[p.y][p.x] = value
    }

    operator fun set(x: Int, y: Int, value: T) = set(Point2D(x, y), value)

    fun points(): Sequence<Point2D> =
        (0 until h).asSequence().flatMap { y -> (0 until w).asSequence().map { x -> Point2D(x, y) } }

    fun values(): List<T> = g.flatten()

    fun pointsWhere(predicate: (T) -> Boolean): Sequence<Point2D> = points().filter { predicate(this[it]) }

    fun count(predicate: (T) -> Boolean): Int = pointsWhere(predicate).count()

    fun squareCornerPoints(p: Point2D, size: Int): List<Point2D> = listOf(
        Point2D(p.x + size, p.y),
        Point2D(p.x, p.y + size),
        Point2D(p.x + size, p.y + size),
    )

    fun squareRotatedCornerPoints(p: Point2D, size: Int): List<List<Point2D>> =
        (0 until size).map { b ->
            val a = size - b
            listOf(
                Point2D(p.x + a, p.y - b),
                Point2D(p.x + b, p.y + a),
                Point2D(p.x + a + b, p.y + a - b),
            )
        }

    fun neighbors4(p: Point2D): List<Point2D> = p.neighbors4().filter(::inBounds)

    fun neighbors8(p: Point2D): List<Point2D> = p.neighbors8().filter(::inBounds)

    fun render(cell: (T) -> String = { it.toString() }): String =
        g.joinToString("\n") { row -> row.joinToString("", transform = cell) }

    override fun toString(): String = render()

    companion object {
        fun <T> parse(
            lines: List<String>,
            outside: T,
            init: (Point2D) -> T = { outside },
            transform: (Char) -> T,
        ): Grid2D<T> {
            val grid = Grid2D(lines.maxOfOrNull { it.length } ?: 0, lines.size, outside, init)
            lines.forEachIndexed { y, line ->
                line.forEachIndexed { x, c -> grid[x, y] = transform(c) }
            }
            return grid
        }

        fun parse(lines: List<String>, trueChar: Char = '#'): Grid2D<Boolean> =
            parse(lines, false) { it == trueChar }
    }
}

fun Grid2D<Boolean>.truePoints(): Sequence<Point2D> = pointsWhere { it }

fun Grid2D<Boolean>.count(): Int = count { it }

fun Grid2D<Boolean>.renderBooleans(trueChar: Char = '#', falseChar: Char = '.'): String =
    render { if (it) trueChar.toString() else falseChar.toString() }
