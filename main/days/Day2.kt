package me.reckter.aoc.days

import me.reckter.aoc.Day
import me.reckter.aoc.solution
import me.reckter.aoc.solve

class Day2 : Day {
    override val day = 2

    val waypoints = "roygbv"

    fun List<String>.distance(): Int =
        this
            .let { listOf("r") + it }
            .zipWithNext()
            .map { (a, b) ->
                val start = waypoints.indexOf(a)
                val end = waypoints.indexOf(b)
                val distance =
                    if (start < end) {
                        end - start
                    } else {
                        waypoints.length - start + end
                    }

                distance
            }.sum()

    override fun solvePart1() {
        loadInput()
            .first()
            .split("")
            .filter { it.isNotBlank() }
            .distance()
            .solution(1)
    }

    override fun solvePart2() {
        loadInput()
            .first()
            .split("")
            .filter { it.isNotBlank() }
            .sortedByDescending { it ->
                if (it == "r") {
                    10
                } else {
                    waypoints.indexOf(it)
                }
            }.distance()
            .solution(2)
    }
}

fun main() = solve<Day2>()
