package leetCode._4100

object Solution_4085 {
  def findColoredRoot(edges: Array[Array[Int]], colors: String): Int = {
    val n = colors.length
    val cnts = Array.ofDim[Int](n, 3)
    val mp = Map('W' -> 0, 'R' -> 1, 'B' -> 2)

    edges.foreach { case Array(x, y) =>
      cnts(x)(mp(colors(y))) += 1
      cnts(y)(mp(colors(x))) += 1
    }

    val invalid = cnts.indices.exists { x =>
      val colorX = mp(colors(x))
      val cnt = cnts(x)

      cnt.sum > 3 || cnt(colorX) > 0 || cnt((colorX + 2) % 3) > 1
    }

    if (invalid) -1
    else cnts.indices.find { x =>
      val colorX = mp(colors(x))
      cnts(x).sum < 3 && cnts(x)((colorX + 2) % 3) == 0
    }.getOrElse(-1)
  }
}
