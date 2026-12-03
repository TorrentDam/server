package com.github.lavrov.bittorrent.app.server

import cats.effect.IO
import cats.effect.std.Dispatcher
import org.legogroup.woof.{LogLevel, Logger, given}
import org.typelevel.log4cats.{LoggerFactory, SelfAwareStructuredLogger}

object Platform {

  def registerSignalHandler: IO[Unit] = IO.unit

  def registerSlf4j(logger: Logger[IO])(using Dispatcher[IO]): IO[Unit] = IO.unit

  def loggerFactory(using logger: Logger[IO]): LoggerFactory[IO] =
    new LoggerFactory[IO] {
      def getLoggerFromName(name: String): SelfAwareStructuredLogger[IO] = bridge
      def fromName(name: String): IO[SelfAwareStructuredLogger[IO]] = IO.pure(bridge)

      private def bridge: SelfAwareStructuredLogger[IO] =
        new SelfAwareStructuredLogger[IO] {
          def isTraceEnabled: IO[Boolean] = IO.pure(true)
          def isDebugEnabled: IO[Boolean] = IO.pure(true)
          def isInfoEnabled: IO[Boolean] = IO.pure(true)
          def isWarnEnabled: IO[Boolean] = IO.pure(true)
          def isErrorEnabled: IO[Boolean] = IO.pure(true)

          def trace(message: => String): IO[Unit] = logger.trace(message)
          def trace(t: Throwable)(message: => String): IO[Unit] = logger.doLog(LogLevel.Trace, s"$message\n$t")
          def trace(ctx: Map[String, String])(message: => String): IO[Unit] = logger.trace(message)
          def trace(ctx: Map[String, String], t: Throwable)(message: => String): IO[Unit] =
            logger.doLog(LogLevel.Trace, s"$message\n$t")

          def debug(message: => String): IO[Unit] = logger.debug(message)
          def debug(t: Throwable)(message: => String): IO[Unit] = logger.doLog(LogLevel.Debug, s"$message\n$t")
          def debug(ctx: Map[String, String])(message: => String): IO[Unit] = logger.debug(message)
          def debug(ctx: Map[String, String], t: Throwable)(message: => String): IO[Unit] =
            logger.doLog(LogLevel.Debug, s"$message\n$t")

          def info(message: => String): IO[Unit] = logger.info(message)
          def info(t: Throwable)(message: => String): IO[Unit] = logger.doLog(LogLevel.Info, s"$message\n$t")
          def info(ctx: Map[String, String])(message: => String): IO[Unit] = logger.info(message)
          def info(ctx: Map[String, String], t: Throwable)(message: => String): IO[Unit] =
            logger.doLog(LogLevel.Info, s"$message\n$t")

          def warn(message: => String): IO[Unit] = logger.warn(message)
          def warn(t: Throwable)(message: => String): IO[Unit] = logger.doLog(LogLevel.Warn, s"$message\n$t")
          def warn(ctx: Map[String, String])(message: => String): IO[Unit] = logger.warn(message)
          def warn(ctx: Map[String, String], t: Throwable)(message: => String): IO[Unit] =
            logger.doLog(LogLevel.Warn, s"$message\n$t")

          def error(message: => String): IO[Unit] = logger.error(message)
          def error(t: Throwable)(message: => String): IO[Unit] = logger.doLog(LogLevel.Error, s"$message\n$t")
          def error(ctx: Map[String, String])(message: => String): IO[Unit] = logger.error(message)
          def error(ctx: Map[String, String], t: Throwable)(message: => String): IO[Unit] =
            logger.doLog(LogLevel.Error, s"$message\n$t")
        }
    }
}
