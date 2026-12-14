package leetCode._4100

object Solution_4071 {
  def minRotations(n: Int, s: String): Int = {
    val end = s.last.asDigit
    val (base, mn) = ("0" + s).sliding(2).foldLeft((0, 0)) {
      case ((base, mn), p) =>
        val x = p.head.asDigit
        val y = p.last.asDigit
        val op = math.min(math.abs(x - y), 10 - math.abs(x - y))
        (base + op, math.min(mn, math.min(math.abs(x - end), 10 - math.abs(x - end)) - op))
    }
    base + mn
  }
}
