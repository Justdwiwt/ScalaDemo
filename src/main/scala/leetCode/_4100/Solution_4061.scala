package leetCode._4100

object Solution_4061 {
  def minQueenMoves(source: Array[Int], target: Array[Int]): Int = {
    val (sx, sy) = (source(0), source(1))
    val (tx, ty) = (target(0), target(1))
    if (sx == tx && sy == ty) 0
    else if (sx == tx || sy == ty || math.abs(sx - tx) == math.abs(sy - ty)) 1
    else 2
  }
}
