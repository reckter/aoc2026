package me.reckter.aoc.days

import me.reckter.aoc.Day
import me.reckter.aoc.cords.d2.Coord2D
import me.reckter.aoc.cords.d2.minus
import me.reckter.aoc.cords.d2.plus
import me.reckter.aoc.parseMap
import me.reckter.aoc.solution
import me.reckter.aoc.solve
import me.reckter.aoc.time

class Day3 : Day {
    override val day = 3

    enum class Tile {
        Empty,
        Tree,
    }

    val map by lazy {
        loadInput()
            .parseMap {
                when (it) {
                    '#' -> Tile.Tree
                    '.' -> Tile.Empty
                    else -> error("invalid tile $it")
                }
            }
    }

    override fun solvePart1() {
        map.entries
            .filter { it.value == Tile.Tree }
            .sumOf { (start) ->
                generateSequence(1) { it + 1 }
                    .takeWhile { map.containsKey(start + Coord2D(0, it)) }
                    .takeWhile { map.containsKey(start + Coord2D(it, 0)) }
                    .filter { map[start + Coord2D(0, it)] == Tile.Tree }
                    .filter { map[start + Coord2D(it, 0)] == Tile.Tree }
                    .filter { map[start + Coord2D(it, it)] == Tile.Tree }
                    .count()
            }.solution(1)
    }

    override fun solvePart2() {
        val trees =
            map.entries
                .filter { it.value == Tile.Tree }

        trees
            .sumOf { (start) ->
                trees
                    .filter { it.key.x > start.x && it.key.y >= start.y }
                    .map { it.key - start }
                    .filter { map[start + it] == Tile.Tree }
                    .filter { map[start + Coord2D(it.x - it.y, it.x + it.y)] == Tile.Tree }
                    .filter { map[start + Coord2D(-it.y, it.x)] == Tile.Tree }
                    .count()
            }.solution(2)
    }
}

fun main() = time<Day3>()
