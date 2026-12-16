package leetCode._4100

object Solution_4073 {
  def countGoodStrings(n: Long): Int = {
    val mod = 1000000007L

    def mul(a: Array[Array[Long]], b: Array[Array[Long]]): Array[Array[Long]] =
      Array.tabulate(a.length, b(0).length)((i, j) =>
        b.indices.foldLeft(0L)((s, k) => (s + a(i)(k) * b(k)(j)) % mod))

    val m = Array(Array(1L, 1L), Array(1L, 0L))
    val f = Array(Array(2L), Array(0L))

    @scala.annotation.tailrec
    def loop(a: Array[Array[Long]], e: Long, res: Array[Array[Long]]): Long =
      if (e == 0) res(0)(0)
      else loop(mul(a, a), e >> 1, if ((e & 1) == 1) mul(a, res) else res)

    loop(m, n - 1, f).toInt
  }
}
