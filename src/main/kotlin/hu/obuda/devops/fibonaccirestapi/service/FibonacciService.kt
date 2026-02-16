package hu.obuda.devops.fibonaccirestapi.service

import org.springframework.stereotype.Service

@Service
class FibonacciService {
    fun fibonacci(n: Int): Int {
        if (n <= 1) return n
        var a = 0
        var b = 1

        for (i in 2..n) {
            val temp = a + b
            a = b
            b = temp
        }
        return b
    }
}