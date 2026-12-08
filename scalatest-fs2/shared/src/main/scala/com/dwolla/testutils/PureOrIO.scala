package com.dwolla.testutils

import cats.effect.IO
import fs2._
import org.scalatest.compatible.Assertion

sealed trait PureOrIO[T[_]] {
  def ioStream(s: Stream[T, Assertion]): Stream[IO, Assertion]
}

object PureOrIO {

  implicit val pure: PureOrIO[Pure] = new PureOrIO[Pure] {
    override def ioStream(s: Stream[Pure, Assertion]): Stream[IO, Assertion] = s.covary[IO]
  }

  implicit val io: PureOrIO[IO] = new PureOrIO[IO] {
    override def ioStream(s: Stream[IO, Assertion]): Stream[IO, Assertion] = s
  }

}
