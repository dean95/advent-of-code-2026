fun main() {
    val colorsToIndices = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5
    )

    val colorsSize = colorsToIndices.size

    fun distance(from: Int, to: Int) = if (to > from) to - from else colorsSize + (to - from)

    fun part1(input: String): Int {
        var totalDistance = 0
        var currentPosition = 0

        for (color in input) {
            val targetPosition = colorsToIndices[color]!!

            totalDistance += distance(currentPosition, targetPosition)
            currentPosition = targetPosition
        }

        return totalDistance
    }

    fun part2(input: String): Int {
        val frequencies = input.groupingBy { colorsToIndices[it]!! }.eachCount().toMutableMap()

        var currentPosition = 0
        var totalDistance = 0

        while (frequencies.isNotEmpty()) {
            var nextPosition = currentPosition

            while (nextPosition !in frequencies) {
                nextPosition = (nextPosition + colorsSize - 1) % colorsSize
            }

            val frequency = frequencies.remove(nextPosition)!!

            totalDistance += distance(currentPosition, nextPosition)
            totalDistance += (frequency - 1) * colorsSize

            currentPosition = nextPosition
        }

        return totalDistance
    }

    val input = readInput("Day02")
    part1(input.first()).println()
    part2(input.first()).println()
}
