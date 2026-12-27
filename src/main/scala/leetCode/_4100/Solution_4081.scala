package leetCode._4100

object Solution_4081 {
  def maxPrimeSubset(n: Int, s: Int): List[Int] = {
    val primes = (2 to 1000)
      .filter(x => (2 to math.sqrt(x).toInt).forall(x % _ != 0))
      .takeWhile(_ <= n)

    val m = primes.length
    val inf = Int.MaxValue / 2

    val f = Array.fill(m + 1, s + 1)(inf)
    f(m)(0) = 0

    (m - 1 to 0 by -1).foreach { i =>
      val x = primes(i)
      (0 to s).foreach { j =>
        f(i)(j) =
          if (j < x) f(i + 1)(j)
          else math.min(f(i + 1)(j), f(i + 1)(j - x) + 1)
      }
    }

    val target = (s to 0 by -1)
      .find(f(0)(_) != inf)
      .getOrElse(0)

    (0 until m).foldLeft((target, List.empty[Int])) {
      case ((remaining, ans), i) =>
        val x = primes(i)

        if (remaining > 0 && remaining >= x && f(i + 1)(remaining - x) + 1 <= f(i + 1)(remaining))
          (remaining - x, ans :+ x)
        else (remaining, ans)
    }._2
  }
}
