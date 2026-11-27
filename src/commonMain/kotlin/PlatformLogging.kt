package dev.mosaify.client.snyk

internal abstract class PlatformLogger {
    open val isTraceEnabled: Boolean = false

    open fun trace(message: () -> String) = println(message())
    open fun trace(throwable: Throwable, message: () -> String) = println("${message()}: $throwable")
    open fun debug(message: () -> String) = println(message())
    open fun debug(throwable: Throwable, message: () -> String) = println("${message()}: $throwable")
    open fun info(message: () -> String) = println(message())
    open fun info(throwable: Throwable, message: () -> String) = println("${message()}: $throwable")
    open fun warn(message: () -> String) = println(message())
    open fun warn(throwable: Throwable, message: () -> String) = println("${message()}: $throwable")
    open fun error(message: () -> String) = println(message())
    open fun error(throwable: Throwable, message: () -> String) = println("${message()}: $throwable")
    open fun fatal(message: () -> String) = println(message())
    open fun fatal(throwable: Throwable, message: () -> String) = println("${message()}: $throwable")
}

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal expect object PlatformLogging : PlatformLogger
