package leetCode._4100

object Solution_4059 {
  def largestPower(nums: Array[Int]): Array[Int] = {
    val ans = Array.fill(15)(0)
    val maxBit = 31 - java.lang.Integer.numberOfLeadingZeros(nums.max)

    (maxBit to 0 by -1).foldLeft(nums.toList.grouped(nums.length).map(_.toList).toList) {
      case (groups, i) =>
        val (next, cnt, _) = groups.foldLeft((List.empty[List[Int]], 0, false)) {
          case ((nxt, c, stopped), a) =>
            if (stopped) (nxt :+ a, c, true)
            else {
              val (ones, zeros) = a.partition(x => ((x >> i) & 1) == 1)
              val updated = nxt ++ List(ones, zeros).filter(_.nonEmpty)
              (updated, c + ones.length, zeros.nonEmpty)
            }
        }
        ans(14 - i) = cnt
        next
    }

    ans
  }
}
