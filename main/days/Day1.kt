package me.reckter.aoc.days

import me.reckter.aoc.Day
import me.reckter.aoc.solution
import me.reckter.aoc.solve
import me.reckter.aoc.toIntegers

class Day1 : Day {
    override val day = 1

    override fun solvePart1() {
        loadInput()
            .toIntegers()
            .groupBy { it }
            .entries
            .sortedByDescending { it.value.size }
            .take(3)
            .map { it.key }
            .reduce { acc, i -> acc * i }
            .solution(1)
    }

    override fun solvePart2() {

        loadInput()
            .toIntegers()
            .groupBy { it }
            .entries
            .sortedBy { it.value.size }
            .take(3)
            .map { it.key }
            .reduce { acc, i -> acc * i }
            .solution(2)
    }
}

fun main() = solve<Day1>()
