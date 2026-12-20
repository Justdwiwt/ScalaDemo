package leetCode._4100

object Solution_4076 {
  def resilientSubarray(nums: Array[Int], k: Int): Int =
    nums.indices.foldLeft((0, 0, 0)) {
      case ((ans, cnt, prev), i) =>
        val r = nums(i) % k
        val c = if (i > 0 && r == prev) cnt + 1 else 1
        val a = if (r * (c - 1) % k == 0) ans.max(c) else ans
        (a, c, r)
    }._1
}
