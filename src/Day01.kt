import java.util.PriorityQueue

fun main() {
    fun solve(input: List<Int>, mostCommon: Boolean = true): Long {
        val freqMap = input.groupingBy { it }.eachCount()

        val heap =
            PriorityQueue<Map.Entry<Int, Int>>(if (mostCommon) compareBy { it.value } else compareByDescending { it.value })

        for (entry in freqMap) {
            heap.offer(entry)

            if (heap.size > 3) {
                heap.poll()
            }
        }

        return heap.fold(1L) { acc, entry -> acc * entry.key }
    }

    fun part1(input: List<String>): Long = solve(input.map(String::toInt))
    fun part2(input: List<String>): Long = solve(input.map(String::toInt), mostCommon = false)

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
