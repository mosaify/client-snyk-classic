package dev.samoylenko.client.snyk

import io.klogging.config.ANSI_INFO
import io.klogging.config.loggingConfiguration
import io.klogging.noCoLogger

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual object PlatformLogging : PlatformLogger() {
    private val rootLogger = noCoLogger("client-snyk-classic")

    init {
        loggingConfiguration { ANSI_INFO() }
    }

    override fun debug(message: () -> String) = rootLogger.debug { message() }
    override fun info(message: () -> String) = rootLogger.info { message() }
    override fun warn(throwable: Throwable, message: () -> String) = rootLogger.warn(throwable) { message() }
}
