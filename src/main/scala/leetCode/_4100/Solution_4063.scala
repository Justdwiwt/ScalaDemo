package leetCode._4100

object Solution_4063 {
  def longestSubarray(nums: Array[Int], k: Int): Int = {
    val n = nums.length
    val prefix = nums.scanLeft(0)((s, x) => Math.floorMod(s.toLong + x, k).toInt)
    val doubled = nums.map(x => Math.floorMod(x.toLong * 2, k).toInt)

    (0 until n).foldLeft(0) { (ans, l) =>
      val seen = Array.fill(k)(false)

      (l until n).foldLeft(ans) { (best, i) =>
        seen(doubled(i)) = true
        val diff = Math.floorMod(prefix(i + 1) - prefix(l), k)

        if (diff == 0 || seen(diff)) best.max(i - l + 1)
        else best
      }
    }
  }
}
