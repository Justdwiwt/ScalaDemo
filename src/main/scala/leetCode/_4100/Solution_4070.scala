package leetCode._4100

object Solution_4070 {
  def minRotations(s: String): Int = s.foldLeft((0, 0)) {
    case ((prev, sum), c) =>
      val curr = c - '0'
      (curr, sum + math.min(math.abs(curr - prev), 10 - math.abs(curr - prev)))
  }._2
}
