package app

import cask.*
import scala.annotation.tailrec
import app.{MyList, MyNil, MyCons}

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

  @cask.postJson("/tail")
  def tailEndpoint(values: Seq[Double]): ujson.Value = {
    val list = MyList(values)
    val result = list.tail.toScalaList
    ujson.Obj("result" -> ujson.Arr.from(result.map(ujson.Num(_))))
  }

  @cask.postJson("/drop")
  def dropEndpoint(values: Seq[Double], n: Int): ujson.Value = {
    val list = MyList(values)
    val result = list.drop(n).toScalaList
    ujson.Obj("result" -> ujson.Arr.from(result.map(ujson.Num(_))))
  }

  @cask.postJson("/drop-while")
  def dropWhileEndpoint(values: Seq[Double], threshold: Double): ujson.Value = {
    val list = MyList(values)
    val result = list.dropWhile(_ < threshold).toScalaList
    ujson.Obj("result" -> ujson.Arr.from(result.map(ujson.Num(_))))
  }

  @cask.postJson("/fold-left")
  def foldLeftEndpoint(values: Seq[Double], init: Double): ujson.Value = {
    val list = MyList(values)
    val result = MyList.foldLeft(list, init)(_ + _)
    ujson.Obj("result" -> ujson.Num(result))
  }

  @cask.postJson("/concat")
  def concatEndpoint(a: Seq[Double], b: Seq[Double]): ujson.Value = {
    val listA = MyList(a)
    val listB = MyList(b)
    val result = MyList.concatenate(listA, listB).toScalaList
    ujson.Obj("result" -> ujson.Arr.from(result.map(ujson.Num(_))))
  }

  @cask.get("/")
  def ping() = "ok"

  initialize()
}