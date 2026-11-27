package dev.mosaify.client.snyk

import io.ktor.util.logging.*

/** `ktor` println logger; level from the `KTOR_LOG_LEVEL` environment variable, FATAL logs as ERROR */
@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual object PlatformLogging : PlatformLogger() {
    private val rootLogger = KtorSimpleLogger(About.NAME)

    override val isTraceEnabled get() = rootLogger.isTraceEnabled

    override fun trace(message: () -> String) = rootLogger.trace(message)
    override fun trace(throwable: Throwable, message: () -> String) = rootLogger.trace(throwable, message)
    override fun debug(message: () -> String) = rootLogger.debug(message)
    override fun debug(throwable: Throwable, message: () -> String) = rootLogger.debug(throwable, message)
    override fun info(message: () -> String) = at(LogLevel.INFO) { rootLogger.info(message()) }
    override fun info(throwable: Throwable, message: () -> String) = at(LogLevel.INFO) { rootLogger.info(message(), throwable) }
    override fun warn(message: () -> String) = at(LogLevel.WARN) { rootLogger.warn(message()) }
    override fun warn(throwable: Throwable, message: () -> String) = at(LogLevel.WARN) { rootLogger.warn(message(), throwable) }
    override fun error(message: () -> String) = at(LogLevel.ERROR) { rootLogger.error(message()) }
    override fun error(throwable: Throwable, message: () -> String) = at(LogLevel.ERROR) { rootLogger.error(message(), throwable) }
    override fun fatal(message: () -> String) = error(message)
    override fun fatal(throwable: Throwable, message: () -> String) = error(throwable, message)

    private inline fun at(level: LogLevel, log: () -> Unit) {
        if (rootLogger.level <= level) log()
    }
}
