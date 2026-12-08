package day2

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import util.readInput

class Day2KtTest {

    @Test
    fun `part 1 - example input`() {
        assertThat(travel(waypoints, "obbvb")).isEqualTo(16)
        assertThat(travel(waypoints, "roygbv")).isEqualTo(11)
        assertThat(travel(waypoints, "vbgyor")).isEqualTo(30)
        assertThat(travel(waypoints, "vvvvvv")).isEqualTo(35)
    }

    @Test
    fun `part 1 - puzzle input`() {
        val program = readInput(2)
        assertThat(travel(waypoints, program)).isEqualTo(3681)
    }
}

