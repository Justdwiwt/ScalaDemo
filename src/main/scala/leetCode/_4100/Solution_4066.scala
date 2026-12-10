package leetCode._4100

object Solution_4066 {
  def maxEqualAdjacentPairs(nums: Array[Int]): Int = {
    val (base, cnt) = nums.sliding(2).foldLeft((0, Map.empty[(Int, Int), Int])) {
      case ((base, cnt), pair) =>
        val x = pair(0)
        val y = pair(1)

        if (x == y) (base + 1, cnt)
        else {
          val key = if (x < y) (x, y) else (y, x)
          (base, cnt.updated(key, cnt.getOrElse(key, 0) + 1))
        }
    }

    base + cnt.values.foldLeft(0)(_ max _)
  }
}
