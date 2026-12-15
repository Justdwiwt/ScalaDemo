package leetCode._4100

object Solution_4072 {
  def maxAlternatingSum(nums: Array[Int]): Long = {
    val neg = Long.MinValue / 2

    val (ans, _, _, _, _) = nums.reverse.foldLeft((neg, neg, neg, neg, neg)) {
      case ((ans, f00, f01, f10, f11), x) =>
        val a = math.max(f11 + x, f00)
        val b = math.max(f10 - x, f01)
        val c = math.max(f01, 0L) + x
        val d = math.max(f00, 0L) - x
        (List(ans, c, a).max, c, d, a, b)
    }
    ans
  }
}
