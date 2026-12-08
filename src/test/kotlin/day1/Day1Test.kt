package day1

import ext.multiplicationOf
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import util.readInput

class Day1KtTest {

    @Test
    fun `part 1 - example input`() {
        val input = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()

        val result = getIdFrequencies(input.lines())
            .getNMostFrequentIds(3)
            .multiplicationOf { it.toLong() }

        assertThat(result).isEqualTo(186276)
    }

    @Test
    fun `part 1 - puzzle input`() {
        val input = readInput(1)

        val result = getIdFrequencies(input.lines())
            .getNMostFrequentIds(3)
            .multiplicationOf { it.toLong() }

        assertThat(result).isEqualTo(134626765)
    }

    @Test
    fun `part 2 - example input`() {
        val input = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()

        val result = getIdFrequencies(input.lines())
            .getNLeastFrequentIds(3)
            .multiplicationOf { it.toLong() }

        assertThat(result).isEqualTo(193050)
    }

    @Test
    fun `part 2 - puzzle input`() {
        val input = readInput(1)

        val result = getIdFrequencies(input.lines())
            .getNLeastFrequentIds(3)
            .multiplicationOf { it.toLong() }

        assertThat(result).isEqualTo(220355787)
    }

}

