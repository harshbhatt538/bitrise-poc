package com.example.bitrisepoc

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GreetingProviderTest {

    private val provider = GreetingProvider()

    @Test
    fun `debug build returns debug greeting`() {
        assertEquals("Hello from Bitrise POC! (debug build)", provider.greetingFor("debug"))
    }

    @Test
    fun `release build returns clean greeting`() {
        assertEquals("Hello from Bitrise POC!", provider.greetingFor("release"))
    }

    @Test
    fun `unknown build type returns fallback greeting`() {
        assertEquals("Hello from Bitrise POC! (unknown build)", provider.greetingFor("staging"))
    }

    @Test
    fun `isReleaseBuild is true for release`() {
        assertTrue(provider.isReleaseBuild("release"))
    }

    @Test
    fun `isReleaseBuild is false for debug`() {
        assertFalse(provider.isReleaseBuild("debug"))
    }
}
