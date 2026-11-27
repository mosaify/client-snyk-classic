package dev.samoylenko.client.snyk

internal abstract class PlatformLogger {
    open fun debug(message: () -> String) = println(message())
    open fun info(message: () -> String) = println(message())
    open fun warn(throwable: Throwable, message: () -> String) = println("${message()}: $throwable")
}

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal expect object PlatformLogging : PlatformLogger
