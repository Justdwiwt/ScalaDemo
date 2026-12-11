package leetCode._4100

object Solution_4067 {
  def maxSubarray(nums: Array[Int]): Int = {
    val cnt = Array.fill(nums.max * 2 + 1)(0)

    @scala.annotation.tailrec
    def shrink(left: Int, i: Int): Int =
      if (cnt(nums(i)) == 0 || left == i) left
      else {
        val y = nums(left)
        val next = left + 1

        (next until i).foreach { j =>
          val z = nums(j)
          cnt(y + z) -= 1
          cnt(math.abs(y - z)) -= 1
        }

        shrink(next, i)
      }

    nums.indices.foldLeft((0, 0)) { case ((left, ans), i) =>
      val x = nums(i)
      val l = shrink(left, i)

      (l until i).foreach { j =>
        val y = nums(j)
        cnt(x + y) += 1
        cnt(math.abs(x - y)) += 1
      }

      (l, ans.max(i - l + 1))
    }._2
  }
}
