package leetCode._4100

object Solution_4084 {
  def lastVisitedCell(grid: Array[Array[Char]]): Array[Int] = {
    val m = grid.length
    val n = grid.head.length

    @annotation.tailrec
    def loop(x: Int, y: Int, visited: Set[(Int, Int)]): Array[Int] = {
      val (nx, ny) = grid(x)(y) match {
        case 'U' => (x - 1, y)
        case 'D' => (x + 1, y)
        case 'L' => (x, y - 1)
        case _ => (x, y + 1)
      }

      if (nx < 0 || nx >= m || ny < 0 || ny >= n || visited((nx, ny))) Array(x, y)
      else loop(nx, ny, visited + ((x, y)))
    }

    loop(0, 0, Set.empty)
  }
}
