import kr.toxicity.hud.location.GuiLocation
import kr.toxicity.hud.location.PixelLocation
import kr.toxicity.hud.shader.HudShader
import kr.toxicity.hud.shader.RenderScale
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class RenderScaleTest {
    private fun shader(offset: Int, x: Double, static: Boolean = false) = HudShader(
        GuiLocation(50.0, 100.0),
        RenderScale(PixelLocation(offset, 0, 1.0), RenderScale.Scale(x, 1.0, static)),
        0, 0, 1.0, 0
    )

    @Test
    fun mixedScalesKeepDefaultShaderReachable() {
        val shaders = sortedMapOf(
            shader(10, 1.0) to 1,
            shader(0, 2.0) to 2,
            shader(-2, 2.0) to 3
        )

        assertEquals(1, shaders[shader(10, 1.0)])
        assertEquals(1, shaders[shader(-10, 1.0)])
        assertEquals(3, shaders.size)
    }

    @Test
    fun staticScaleUsesADistinctShader() {
        assertNotEquals(0, shader(0, 1.0).compareTo(shader(0, 1.0, static = true)))
    }
}
