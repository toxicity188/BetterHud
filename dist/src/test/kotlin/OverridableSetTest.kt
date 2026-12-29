import kr.toxicity.hud.util.OverridableSet
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class OverridableSetTest {
    @Test
    fun addAllKeepsEveryKeyAndTheLastValueForEach() {
        val pointers = OverridableSet<String, Pair<String, Int>>(keyMapper = { it.first })

        assertFalse(pointers.addAll(emptyList()))
        assertTrue(pointers.addAll(listOf("home" to 1, "spawn" to 2, "home" to 3)))
        assertEquals(mapOf("home" to 3, "spawn" to 2), pointers.toMap())
    }
}
