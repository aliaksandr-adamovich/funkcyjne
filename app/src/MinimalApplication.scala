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

  @cask.get("/")
  def ping() = "ok"

  initialize()
}