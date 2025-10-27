package app

import cask.*
import scala.annotation.tailrec

object MinimalApplication extends cask.MainRoutes {

  @cask.get("/")
  def ping() = "ok"

  initialize()
}