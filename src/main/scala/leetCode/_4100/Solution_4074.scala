package leetCode._4100

object Solution_4074 {
  def maxProductPair(nums: Array[Int], target: Int): Array[Int] = nums
    .indices
    .dropRight(1)
    .map(i => (i + 1 until nums.length)
      .collect {
        case j if nums(i) != nums(j) && nums(i) + nums(j) == target =>
          (nums(i) * nums(j), if (nums(i) > nums(j)) Array(i, j) else Array(j, i))
      }
      .reduceOption((a, b) => if (a._1 >= b._1) a else b)
      .getOrElse((Int.MinValue, Array(-1, -1))))
    .reduce((a, b) => if (a._1 >= b._1) a else b)._2
}
