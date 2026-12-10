package com.example.bitrisepoc

class GreetingProvider {
    fun greetingFor(buildType: String): String {
        return when (buildType.lowercase()) {
            "debug" -> "Hello from Bitrise POC! (debug build)"
            "release" -> "Hello from Bitrise POC!"
            else -> "Hello from Bitrise POC! (unknown build)"
        }
    }

    fun isReleaseBuild(buildType: String): Boolean {
        return buildType.equals("release", ignoreCase = true)
    }
}
