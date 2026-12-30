

package org.polyfrost.polysprint.client

import org.polyfrost.compose.render.PolyColor
import org.polyfrost.compose.render.RenderContext

enum class StateIcon(vararg rows: String) {
    SPRINT,
    SNEAK(
        "........",
        "...##...",
        "...##...",
        ".######.",
        "...##...",
        "..####..",
        ".#....#.",
        ".##..##.",
    ),
    FLY(
        "...##...",
        "..####..",
        ".######.",
        "##.##.##",
        "...##...",
        "...##...",
        "...##...",
        "...##...",
    );

    val isSprite: Boolean = rows.isEmpty()

    private val runs: IntArray = buildList {
        rows.forEachIndexed { row, line ->
            for (run in Regex("#+").findAll(line)) {
                add(run.range.first)
                add(row)
                add(run.value.length)
            }
        }
    }.toIntArray()

    fun draw(ctx: RenderContext, x: Float, y: Float, pixel: Float, color: PolyColor) {
        for (i in runs.indices step 3) {
            ctx.rect(x + runs[i] * pixel, y + runs[i + 1] * pixel, runs[i + 2] * pixel, pixel, color)
        }
    }
}
