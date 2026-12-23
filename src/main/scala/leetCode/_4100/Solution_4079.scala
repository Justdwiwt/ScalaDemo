package leetCode._4100

object Solution_4079 {
  private val MX = 1000001

  private val (primes, pSum) = {
    val isPrime = Array.fill(MX)(true)
    isPrime(0) = false
    isPrime(1) = false

    (2 until MX).foreach { i =>
      if (isPrime(i) && i.toLong * i < MX)
        (i * i until MX by i).foreach(isPrime(_) = false)
    }

    (2 until MX).filter(isPrime).foldLeft((List.empty[Int], List.empty[Int], 0)) {
      case ((ps, sums, sum), p) =>
        val next = sum + p
        (p :: ps, next :: sums, next)
    } match {
      case (ps, sums, _) => (ps.reverse.toArray, sums.reverse.toArray)
    }
  }

  def maxPrimes(n: Int, s: Int): List[Int] = {
    val i = primes.takeWhile(_ <= n).length
    val j = pSum.take(i).takeWhile(_ <= s).length
    primes.take(j).toList
  }
}
