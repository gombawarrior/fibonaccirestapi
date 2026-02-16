package hu.obuda.devops.fibonaccirestapi.service

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.assertThrows

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class FibonacciServiceTest {

    private val underTest = FibonacciService()
    @Test
    fun `should return 0 when input is 0`() {
        // given
        val input = 0
        // when
        val result = underTest.fibonacci(input)
        // then
        Assertions.assertEquals(0, result)
    }

    @Test
    fun `should return 1 when input is 1`() {
        // given
        val input = 1
        // when
        val result = underTest.fibonacci(input)
        // then
        Assertions.assertEquals(1, result)
    }

    @Test
    fun `should return 5 when input is 5`() {
        // given
        val input = 5 // Sequence: 0, 1, 1, 2, 3, 5
        // when
        val result = underTest.fibonacci(input)
        // then
        Assertions.assertEquals(5, result)
    }

    @Test
    fun `should return 55 when input is 10`() {
        // given
        val input = 10
        // when
        val result = underTest.fibonacci(input)
        // then
        Assertions.assertEquals(55, result)
    }

    @Test
    fun `should handle larger numbers like 20`() {
        // given
        val input = 20
        // when
        val result = underTest.fibonacci(input)
        // then
        Assertions.assertEquals(6765, result)
    }
}