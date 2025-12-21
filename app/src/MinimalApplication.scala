package app

import cask.*
import scala.annotation.tailrec

object MinimalApplication extends cask.MainRoutes {

  def isSorted[A](xs: Seq[A])(cmp: (A, A) => Boolean): Boolean =
    xs.view.zip(xs.view.drop(1)).forall { case (a, b) => cmp(a, b) }

  @cask.postJson("/is-sorted")
  def isSortedEndpoint(
                        values: Seq[Double], order: String = "asc", strict: Boolean = false
                      ): ujson.Value = {
    val cmp: (Double, Double) => Boolean = order match {
      case "asc" => if (strict) _ < _ else _ <= _
      case "desc" => if (strict) _ > _ else _ >= _
      case other => throw new IllegalArgumentException(s"""Unknown "order": $other""")
    }
    ujson.Obj("sorted" -> isSorted(values)(cmp))
  }

  def reduce3to2[A, B, C, D](f: (A, B, C) => D): ((A, B), C) => D = {
    case ((a, b), c) => f(a, b, c)
  }

  @cask.postJson("/sum3")
  def sum3Endpoint(a: Seq[Double], b: Seq[Double], c: Seq[Double]): ujson.Value = {
    require(a.length == b.length && b.length == c.length, "All lists must have equal length")
    val sum3 = (x: Double, y: Double, z: Double) => x + y + z
    val sum2 = reduce3to2(sum3)
    val ab = a.zip(b)
    val abc = ab.zip(c)
    val res = abc.map { case (pair, z) => sum2(pair, z) }
    ujson.Obj("result" -> ujson.Arr.from(res.map(ujson.Num(_))))
  }

  def setHead[A](xs: List[A], x: A): List[A] = x :: xs

  @cask.postJson("/set-head")
  def setHeadEndpoint(values: Seq[Double], value: Double): ujson.Value =
    ujson.Obj("result" -> ujson.Arr.from(setHead(values.toList, value).map(ujson.Num(_))))

  def insertAt[A](xs: List[A], idx: Int, x: A): List[A] = {
    require(idx >= 0 && idx <= xs.length, s"Index $idx out of 0..${xs.length}")
    val (l, r) = xs.splitAt(idx)
    l ::: (x :: r)
  }

  @cask.postJson("/insert-at")
  def insertAtEndpoint(values: Seq[Double], index: Int, value: Double): ujson.Value =
    ujson.Obj("result" -> ujson.Arr.from(insertAt(values.toList, index, value).map(ujson.Num(_))))

  @cask.postJson("/squares2")
  def squares2Endpoint(a: Seq[Double], b: Seq[Double]): ujson.Value = {
    require(a.length == b.length, "Lists must have equal length")
    val rows = a.zip(b).map { case (x, y) => ujson.Arr(ujson.Num(x * x), ujson.Num(y * y)) }
    ujson.Obj("result" -> ujson.Arr.from(rows))
  }


  def safeAppend[A](xs: List[A], idx: Int, x: A): Option[List[A]] =
    if (idx >= 0 && idx <= xs.length)
      Some(xs.take(idx) ++ (x :: xs.drop(idx)))
    else None

  @cask.postJson("/safe-append")
  def safeAppendEndpoint(values: Seq[Double], index: Int, value: Double): ujson.Value = {
    val result = safeAppend(values.toList, index, value)

    result match {
      case Some(list) => ujson.Obj("result" -> ujson.Arr.from(list.map(ujson.Num(_))))
      case None => ujson.Obj("result" -> ujson.Null)
    }
  }

  def mean(xs: Seq[Double]): Option[Double] =
    if (xs.isEmpty) None else Some(xs.sum / xs.length)

  def variance(xs: Seq[Double]): Option[Double] =
    mean(xs).flatMap(m => mean(xs.map(x => math.pow(x - m, 2))))

  @cask.postJson("/variance")
  def varianceEndpoint(values: Seq[Double]): ujson.Value = {
    variance(values) match {
      case Some(v) => ujson.Obj("result" -> ujson.Num(v))
      case None => ujson.Obj("result" -> ujson.Null)
    }
  }

  def mergeOptions[A](a: Option[List[A]], b: Option[List[A]]): Option[List[A]] =
    for {
      listA <- a
      listB <- b
    } yield listA ++ listB

  @cask.postJson("/merge-options")
  def mergeOptionsEndpoint(a: ujson.Value, b: ujson.Value): ujson.Value = {
    def toOptList(v: ujson.Value): Option[List[Double]] =
      if (v == ujson.Null) None
      else Some(v.arr.map(_.num.toDouble).toList)

    val optA = toOptList(a)
    val optB = toOptList(b)

    val result = mergeOptions(optA, optB)

    result match {
      case Some(list) => ujson.Obj("result" -> ujson.Arr.from(list.map(ujson.Num(_))))
      case None => ujson.Obj("result" -> ujson.Null)
    }
  }

  def mojeMap[A, B, C](a: Option[A], b: Option[B])(f: (A, B) => C): Option[C] =
    a.flatMap(aa => b.map(bb => f(aa, bb)))

  @cask.postJson("/moje-map")
  def mojeMapEndpoint(a: ujson.Value, b: ujson.Value): ujson.Value = {
    val optA = if (a == ujson.Null) None else Some(a.num.toDouble)
    val optB = if (b == ujson.Null) None else Some(b.num.toDouble)

    val result = mojeMap(optA, optB)(_ + _)

    result match {
      case Some(sum) => ujson.Obj("result" -> ujson.Num(sum))
      case None => ujson.Obj("result" -> ujson.Null)
    }
  }

  def meanEither(xs: Seq[Double]): Either[String, Double] =
    if (xs.isEmpty) Left("Empty list")
    else Right(xs.sum / xs.length)

  @cask.postJson("/mean-either")
  def meanEitherEndpoint(values: Seq[Double]): ujson.Value = {
    meanEither(values) match {
      case Right(mean) => ujson.Obj("result" -> ujson.Num(mean))
      case Left(error) => ujson.Obj("error" -> ujson.Str(error))
    }
  }

  @cask.get("/")
  def ping() = "ok"

  initialize()
}