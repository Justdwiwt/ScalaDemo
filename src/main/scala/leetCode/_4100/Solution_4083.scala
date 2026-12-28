package leetCode._4100

object Solution_4083 {
  def minDeletions(nums: Array[Int]): Int =
    nums.tail.foldLeft((0, nums.head)) {
      case ((count, prev), v) =>
        if (prev == v) (count + 1, v)
        else (count, v)
    }._1
}
