package me.reckter.aoc.days

import me.reckter.aoc.Day
import me.reckter.aoc.solution
import me.reckter.aoc.solve

class Day4 : Day {
    override val day = 4

    fun findInstructionLength(barcode: String): Int =
        (1..barcode.length)
            .asSequence()
            .filter { length ->
                barcode
                    .withIndex()
                    .groupBy { it.index % length }
                    .all {
                        it.value
                            .map { it.value }
                            .filter { it != '?' }
                            .distinct()
                            .count() <= 1
                    }
            }.first()

    override fun solvePart1() {
        loadInput()
            .sumOf { findInstructionLength(it) }
            .solution(1)
    }

    override fun solvePart2() {
        loadInput()
            .joinToString("")
            .let { findInstructionLength(it) }
            .solution(2)
    }
}

fun main() = solve<Day4>()
