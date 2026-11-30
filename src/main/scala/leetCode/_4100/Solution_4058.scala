package leetCode._4100

object Solution_4058 {
  def maxValue(nums: Array[Int]): Long = {
    val alterSum = nums.zipWithIndex.map { case (x, i) =>
      if (i % 2 == 0) x.toLong else -x.toLong
    }.sum

    val (_, _, mx) = nums.indices.drop(1).foldLeft((0L, 0L, 0L)) {
      case ((f0, f1, mx), i) =>
        val d = nums(i).toLong - nums(i - 1)
        val v = if (i % 2 == 0) -d else d
        val nf1 = math.max(f0, 0L) + v
        (f1, nf1, math.max(mx, nf1))
    }

    alterSum + mx * 2
  }
}
