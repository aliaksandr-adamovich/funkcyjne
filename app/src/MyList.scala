package app

sealed trait MyList[+A] {
  def tail: MyList[A]

  def drop(n: Int): MyList[A]

  def dropWhile(f: A => Boolean): MyList[A]

  def foldLeft[B](z: B)(f: (B, A) => B): B

  def toScalaList: List[A]
}

case object MyNil extends MyList[Nothing] {
  def tail: MyList[Nothing] = MyNil

  def drop(n: Int): MyList[Nothing] = MyNil

  def dropWhile(f: Nothing => Boolean): MyList[Nothing] = MyNil

  def foldLeft[B](z: B)(f: (B, Nothing) => B): B = z

  def toScalaList: List[Nothing] = Nil
}

case class MyCons[+A](head: A, tailList: MyList[A]) extends MyList[A] {
  def tail: MyList[A] = tailList

  def drop(n: Int): MyList[A] =
    if (n <= 0) this else tailList.drop(n - 1)

  def dropWhile(f: A => Boolean): MyList[A] = this match {
    case MyCons(h, t) if f(h) => t.dropWhile(f)
    case _ => this
  }

  def foldLeft[B](z: B)(f: (B, A) => B): B =
    tailList.foldLeft(f(z, head))(f)

  def toScalaList: List[A] =
    head :: tailList.toScalaList
}

object MyList {
  def apply[A](xs: Seq[A]): MyList[A] =
    if (xs.isEmpty) MyNil else MyCons(xs.head, apply(xs.tail))

  def concatenate[A](a: MyList[A], b: MyList[A]): MyList[A] = a match {
    case MyNil => b
    case MyCons(h, t) => MyCons(h, concatenate(t, b))
  }

  def foldLeft[A, B](list: MyList[A], z: B)(f: (B, A) => B): B =
    list.foldLeft(z)(f)

}
