package com.github.lavrov.bittorrent.app.server

import cats.effect.IO
import cats.effect.std.Dispatcher
import org.legogroup.woof.Logger
import org.legogroup.woof.slf4j.registerSlf4j
import org.typelevel.log4cats.LoggerFactory
import org.typelevel.log4cats.slf4j.Slf4jFactory
import sun.misc.Signal

object Platform {

  def registerSignalHandler: IO[Unit] =
    IO {
      Signal.handle(new Signal("INT"), _ => System.exit(0))
    }

  def registerSlf4j(logger: Logger[IO])(using Dispatcher[IO]): IO[Unit] =
    logger.registerSlf4j

  def loggerFactory: LoggerFactory[IO] =
    Slf4jFactory.create[IO]
}