fun main() {
    val testInput = readInput("Day05_test")
    check(part1(testInput) == 4268)
    val input = readInput("Day05")
    println(part1(input))

    check(part2(testInput) == 35332647)
    println(part2(input))
}

private fun part1(input: List<String>): Int {
    return input
        .first()
        .split(" ")
        .toMicrowaveCodes()
        .press3Buttons()
}

private fun part2(input: List<String>): Int {
    return input
        .first()
        .split(" ")
        .toMicrowaveCodes()
        .pressAnyButton()
}

private sealed interface Operation {
    value class Number(val i: Int) : Operation
    value class Multiply(val i: Int) : Operation
    value class Divide(val i: Int) : Operation
    value class Replace(val oi: Int, val ni: Int) : Operation
    data object Octal : Operation
    data object Backspace : Operation
}

private fun List<String>.toMicrowaveCodes(): List<Operation> {
    return map { op ->
        val content = op.trimStart('[').trimEnd(']')
        when {
            content == "bksp" -> Operation.Backspace
            content == "oct" -> Operation.Octal
            content.first() == '*' -> Operation.Multiply(content.last().digitToInt())
            content.first() == '/' -> Operation.Divide(content.last().digitToInt())
            content.contains("->") -> Operation.Replace(content.first().digitToInt(), content.last().digitToInt())
            else -> Operation.Number(content.toInt())
        }
    }
}

private fun pressButton(display: String, op: Operation): String {
    return when (op) {
        Operation.Backspace -> {
            if (display.length == 1) "0"
            else (display.dropLast(1))
        }

        is Operation.Divide -> {
            (display.toInt() / op.i).toString()
        }

        is Operation.Multiply -> {
            (display.toInt() * op.i).toString()
        }

        is Operation.Number -> {
            if (display == "0") op.i.toString()
            else "$display${op.i}"
        }

        Operation.Octal -> {
            display.toInt().toString(8)
        }

        is Operation.Replace -> {
            display.replace(op.oi.digitToChar(), op.ni.digitToChar())
        }
    }
}

private fun List<Operation>.press3Buttons(): Int {
    val displayList = mutableListOf<Int>()
    forEach { i ->
        val first = pressButton("0", i)
        displayList += first.toInt()

        forEach { j ->
            val second = pressButton(first, j)
            displayList += second.toInt()

            forEach { k ->
                val third = pressButton(second, k)
                displayList += third.toInt()
            }
        }
    }
    return displayList.distinct().sum()
}

private fun List<Operation>.pressAnyButton(): Int {
    val displayList = mutableSetOf(0)

    do {
        var found = false
        displayList.toList().forEach { display ->
            val d = display.toString()

            forEach { op ->
                val dn = pressButton(d, op)
                if (dn.toInt() !in displayList && dn.length < 5) {
                    displayList += dn.toInt()
                    found = true
                }
            }
        }
    } while (found)

    return displayList.toList().sum()
}
