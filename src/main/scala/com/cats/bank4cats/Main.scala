package com.cats.bank4cats

import cats.effect.{IO, IOApp}

object Main extends IOApp.Simple:
  val run = Bank4catsServer.run[IO]
