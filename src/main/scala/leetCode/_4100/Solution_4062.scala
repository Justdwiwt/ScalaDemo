package leetCode._4100

object Solution_4062 {
  def canTransform(source: Array[Int], target: Array[Int]): Boolean =
    source.map(_.toLong).sum == target.map(_.toLong).sum
}
