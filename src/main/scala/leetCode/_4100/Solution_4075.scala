package leetCode._4100

object Solution_4075 {
  def resilientSubarray(nums: Array[Int], k: Int): Int =
    nums.zipWithIndex.foldLeft((0, 0, 0)) {
      case ((ans, cnt, prev), (x, i)) =>
        val r = x % k
        val c = if (i > 0 && r == prev) cnt + 1 else 1
        (if (r * (c - 1) % k == 0) ans.max(c) else ans, c, r)
    }._1
}
