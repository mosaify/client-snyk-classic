package dev.mosaify.client.snyk

import io.klogging.noCoLogger

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual object PlatformLogging : PlatformLogger() {
    private val rootLogger = noCoLogger(About.NAME)

    override val isTraceEnabled get() = rootLogger.isTraceEnabled()

    override fun trace(message: () -> String) = rootLogger.trace { message() }
    override fun trace(throwable: Throwable, message: () -> String) = rootLogger.trace(throwable) { message() }
    override fun debug(message: () -> String) = rootLogger.debug { message() }
    override fun debug(throwable: Throwable, message: () -> String) = rootLogger.debug(throwable) { message() }
    override fun info(message: () -> String) = rootLogger.info { message() }
    override fun info(throwable: Throwable, message: () -> String) = rootLogger.info(throwable) { message() }
    override fun warn(message: () -> String) = rootLogger.warn { message() }
    override fun warn(throwable: Throwable, message: () -> String) = rootLogger.warn(throwable) { message() }
    override fun error(message: () -> String) = rootLogger.error { message() }
    override fun error(throwable: Throwable, message: () -> String) = rootLogger.error(throwable) { message() }
    override fun fatal(message: () -> String) = rootLogger.fatal { message() }
    override fun fatal(throwable: Throwable, message: () -> String) = rootLogger.fatal(throwable) { message() }
}
