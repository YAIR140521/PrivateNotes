package com.example.loginqa

import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun camposVacios() {

        val email = ""
        val password = ""

        assertTrue(email.isEmpty())
        assertTrue(password.isEmpty())
    }

    @Test
    fun correoValido() {

        val email = "test@gmail.com"

        assertTrue(email.contains("@"))
    }

    @Test
    fun passwordCorta() {

        val password = "123"

        assertFalse(password.length >= 6)
    }

    @Test
    fun loginCorrecto() {

        val email = "test@gmail.com"
        val password = "123456"

        val resultado = email.contains("@") &&
                password.length >= 6

        assertTrue(resultado)
    }
}