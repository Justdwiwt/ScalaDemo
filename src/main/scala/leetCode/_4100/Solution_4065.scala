package leetCode._4100

object Solution_4065 {
  def rearrangeArray(nums: Array[Int]): Array[Int] = {
    val freq = nums.groupBy(identity).map { case (k, v) => k -> v.length }

    def loop(freq: Map[Int, Int]): Array[Int] = {
      if (freq.isEmpty) Array.emptyIntArray
      else {
        val arr = freq.keys.toArray.sorted
        val next = freq.flatMap { case (k, v) =>
          if (v == 1) None else Some(k -> (v - 1))
        }
        arr ++ loop(next)
      }
    }

    loop(freq)
  }
}
