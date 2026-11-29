package leetCode._4100

object Solution_4057 {
  def countIntersectingIntervals(intervals: Array[Array[Int]]): Long = {
    val starts = intervals.map(_.head).sorted
    val ends = intervals.map(_(1)).sorted

    starts.zipWithIndex.foldLeft((0, 0L)) {
      case ((k, ans), (start, i)) =>
        var j = k
        while (j < ends.length && start > ends(j)) j += 1
        (j, ans + i - j)
    }._2
  }
}
