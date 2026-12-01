fun main() {
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    val input = readInput("Day01")
    println(part1(input))

    check(part2(testInput) == 193050)
    println(part2(input))
}

private fun part1(input: List<String>): Int {
    return input
        .map { it.toInt() }
        .groupBy { it }
        .mapValues { it.value.size }
        .toList()
        .sortedByDescending { it.second }
        .take(3)
        .fold(1) { acc, pair -> pair.first * acc }
}

private fun part2(input: List<String>): Int {
    return input
        .map { it.toInt() }
        .groupBy { it }
        .mapValues { it.value.size }
        .toList()
        .sortedBy { it.second }
        .take(3)
        .fold(1) { acc, pair -> pair.first * acc }
}
