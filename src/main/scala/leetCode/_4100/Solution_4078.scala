package leetCode._4100

object Solution_4078 {
  def threeFibonacciSum(n: Int): Boolean = {
    @scala.annotation.tailrec
    def loop(a: Int, b: Int, c: Int): Boolean = {
      val sum = a + b + c
      if (sum < n) loop(b, c, b + c)
      else sum == n
    }

    loop(0, 1, 1)
  }
}
