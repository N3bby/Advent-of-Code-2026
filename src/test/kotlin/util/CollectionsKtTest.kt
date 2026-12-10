package util

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class CollectionsKtTest {

    @Test
    fun cartesianProduct() {
        val list1 = listOf('a', 'b')
        val list2 = list1

        val result = cartesianProduct(list1, list2)

        assertThat(result).containsExactlyInAnyOrder(
            'a' to 'a',
            'a' to 'b',
            'b' to 'a',
            'b' to 'b'
        )

    }

    @Test
    fun firstUsingBinarySearch() {
        val list = listOf(
            Position(1, 0),
            Position(2, 1),
            Position(3, 1),
            Position(4, 1)
        )
        assertThat(list.firstUsingBinarySearchIndexed { (_, value) -> value.y == 1 }).isEqualTo(Position(2, 1))

        // Test first element
        val list2 = listOf(
            Position(2, 1),
            Position(3, 1),
            Position(4, 1)
        )
        assertThat(list2.firstUsingBinarySearchIndexed { (_, value) -> value.y == 1 }).isEqualTo(Position(2, 1))

        // Test last element
        val list3 = listOf(
            Position(2, 0),
            Position(3, 0),
            Position(4, 1)
        )
        assertThat(list3.firstUsingBinarySearchIndexed { (_, value) -> value.y == 1 }).isEqualTo(Position(4, 1))
    }

    @Nested
    inner class RepeatingListTest {

        @Test
        fun `get - wraps around`() {
            val list = RepeatingList("abc".toList())
            assertThat(list[0]).isEqualTo('a')
            assertThat(list[3]).isEqualTo('a')
        }

        @Test
        fun `get - uses offset to wrap`() {
            val list = RepeatingList("abc".toList(), 1)
            assertThat(list[0]).isEqualTo('b')
            assertThat(list[1]).isEqualTo('c')
            assertThat(list[2]).isEqualTo('a')
            assertThat(list[3]).isEqualTo('b')
        }

        @Test
        fun `drop - increases offset`() {
            val list = RepeatingList("abc".toList())
            assertThat(list.drop(2)[0]).isEqualTo('c')
            assertThat(list.drop(1).drop(2)[0]).isEqualTo('a')
        }

        @Test
        fun `indexOf - returns first index of element`() {
            val list = RepeatingList("abc".toList())

            assertThat(list.indexOf('a')).isEqualTo(0)
        }

        @Test
        fun `indexOf - takes into account offset`() {
            val list = RepeatingList("abc".toList(), offset = 1)

            assertThat(list.indexOf('a')).isEqualTo(2)
        }

        @Test
        fun `indexOf - returns -1 when element not found`() {
            val list = RepeatingList("abc".toList(), offset = 1)

            assertThat(list.indexOf('d')).isEqualTo(-1)
        }

        @Test
        fun `take - returns n items of list`() {
            val list = RepeatingList("abc".toList())

            assertThat(list.take(6)).isEqualTo(listOf('a', 'b', 'c', 'a', 'b', 'c'))
        }

        @Test
        fun `take - takes into account offset`() {
            val list = RepeatingList("abc".toList())

            assertThat(list.drop(1).take(6)).isEqualTo(listOf('b', 'c', 'a', 'b', 'c', 'a'))
        }

        @Test
        fun `iterator - iterates over elements`() {
            val iterator = RepeatingList("abc".toList()).iterator()

            assertThat(iterator.next()).isEqualTo('a')
            assertThat(iterator.next()).isEqualTo('b')
            assertThat(iterator.next()).isEqualTo('c')
            assertThat(iterator.next()).isEqualTo('a')
        }

        @Test
        fun `iterator - takes into account offset`() {
            val iterator = RepeatingList("abc".toList(), offset = 1).iterator()

            assertThat(iterator.next()).isEqualTo('b')
            assertThat(iterator.next()).isEqualTo('c')
            assertThat(iterator.next()).isEqualTo('a')
            assertThat(iterator.next()).isEqualTo('b')
        }
    }



}
