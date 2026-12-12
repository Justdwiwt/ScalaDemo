package leetCode._4100

object Solution_4068 {
  def maxEarnings(meetings: Array[Array[Int]]): Long = {
    val ms = meetings.sortBy(_(1))
    val ends = ms.map(_(1))
    val end0 = ends.head

    val preMax = Array.fill[Long](ms.length + 1)(Long.MinValue)

    ms.indices.foldLeft(0L) { (ans, i) =>
      val Array(start, end, revenue) = ms(i)

      val j = if (start >= end0) {
        upperBound(ends, start, i)
      } else 0

      val f = revenue.toLong +
        (if (start >= end0) preMax(j) + start else 0L)

      preMax(i + 1) = preMax(i).max(f - end)
      ans.max(f)
    }
  }

  private def upperBound(ends: Array[Int], target: Int, hi: Int): Int =
    (0 until 32).foldLeft((0, hi)) { case ((l, r), _) =>
      if (l >= r) (l, r)
      else {
        val mid = (l + r) >>> 1
        if (ends(mid) <= target) (mid + 1, r)
        else (l, mid)
      }
    }._1
}
