package com.github.lavrov.bittorrent.app.server

import cats.arrow.FunctionK
import cats.effect.IO
import cats.effect.std.Dispatcher
import org.legogroup.woof.{LogLevel, Logger, given}
import org.typelevel.log4cats.LoggerFactory
import org.typelevel.log4cats.{Logger => CatsLogger}

object Platform {

  def registerSignalHandler: IO[Unit] = IO.unit

  def registerSlf4j(logger: Logger[IO])(using Dispatcher[IO]): IO[Unit] = IO.unit

  def loggerFactory(using logger: Logger[IO]): LoggerFactory[IO] =
    new LoggerFactory[IO] {
      def getLogger: CatsLogger[IO] = bridge
      def fromName(name: String): IO[CatsLogger[IO]] = IO.pure(bridge)

      private def bridge: CatsLogger[IO] =
        new CatsLogger[IO] {
          def trace(msg: => String): IO[Unit] = logger.trace(msg)
          def trace(t: Throwable)(msg: => String): IO[Unit] = logger.doLog(LogLevel.Trace, s"$msg\n$t")
          def debug(msg: => String): IO[Unit] = logger.debug(msg)
          def debug(t: Throwable)(msg: => String): IO[Unit] = logger.doLog(LogLevel.Debug, s"$msg\n$t")
          def info(msg: => String): IO[Unit] = logger.info(msg)
          def info(t: Throwable)(msg: => String): IO[Unit] = logger.doLog(LogLevel.Info, s"$msg\n$t")
          def warn(msg: => String): IO[Unit] = logger.warn(msg)
          def warn(t: Throwable)(msg: => String): IO[Unit] = logger.doLog(LogLevel.Warn, s"$msg\n$t")
          def error(msg: => String): IO[Unit] = logger.error(msg)
          def error(t: Throwable)(msg: => String): IO[Unit] = logger.doLog(LogLevel.Error, s"$msg\n$t")
          override def mapK[G[_]](f: FunctionK[IO, G]): CatsLogger[G] =
            new CatsLogger[G] {
              def trace(msg: => String): G[Unit] = f(bridge.trace(msg))
              def trace(t: Throwable)(msg: => String): G[Unit] = f(bridge.trace(t)(msg))
              def debug(msg: => String): G[Unit] = f(bridge.debug(msg))
              def debug(t: Throwable)(msg: => String): G[Unit] = f(bridge.debug(t)(msg))
              def info(msg: => String): G[Unit] = f(bridge.info(msg))
              def info(t: Throwable)(msg: => String): G[Unit] = f(bridge.info(t)(msg))
              def warn(msg: => String): G[Unit] = f(bridge.warn(msg))
              def warn(t: Throwable)(msg: => String): G[Unit] = f(bridge.warn(t)(msg))
              def error(msg: => String): G[Unit] = f(bridge.error(msg))
              def error(t: Throwable)(msg: => String): G[Unit] = f(bridge.error(t)(msg))
            }
        }
    }
}
