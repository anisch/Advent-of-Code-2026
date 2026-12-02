fun main() {
    val testInput = readInput("Day02_test")
    check(part1(testInput) == 16)
    val input = readInput("Day02")
    println(part1(input))

    val testInput2 = readInput("Day02_test2")
    check(part2(testInput2) == 103)
    println(part2(input))
}

const val waypoinst = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv"

private fun part1(input: List<String>): Int {
    var distance = 0
    var start = waypoinst.indexOf("r")
    input.first().forEach {
        val target = waypoinst.indexOf(it, start + 1)
        if (target > -1) {
            distance += target - start
            start = target
        } else {
            val target = waypoinst.indexOf(it)
            distance += (waypoinst.length - start) + target
            start = target
        }
    }
    return distance
}

private fun part2(input: List<String>): Int {
    var distance = 0
    var start = waypoinst.indexOf("r")

    val inputMap = input
        .first()
        .groupBy { it }
        .mapValues { it.value.size }
        .toMutableMap()

    while (!inputMap.values.all { it == 0 }) {
        (val c = first, val dx = second) = inputMap
            .filter { it.value != 0 }
            .map { [c] ->
                val target = waypoinst.indexOf(c, start + 1)
                if (target > -1) {
                    c to target - start
                } else {
                    val target = waypoinst.indexOf(c)
                    c to (waypoinst.length - start) + target
                }
            }
            .maxBy { it.second }

        val count = inputMap[c]!!
        inputMap[c] = count - 1

        distance += dx
        start += dx
        if (start > waypoinst.lastIndex) start -= waypoinst.length
    }

    return distance
}
