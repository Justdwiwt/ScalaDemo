package leetCode._4100

import scala.collection.mutable.ArrayBuffer

object Solution_4064 {
  def longestSubarray(nums: Array[Int], k: Int): Int = {
    val firstPos = Array.fill(k)(-1)
    val lastPos = Array.fill(k)(-1)
    val firstSum = ArrayBuffer(0)

    firstPos(0) = 0
    lastPos(0) = 0

    var s = 0
    var ans = 0

    nums.indices.foreach(i => {
      s = Math.floorMod(s + nums(i), k)
      val r = i + 1
      val l = firstPos(s)

      if (l < 0) {
        firstPos(s) = r
        firstSum += s
      } else ans = ans.max(r - l)

      lastPos(s) = r
    })

    val lastX2 = Array.fill(k)(-1)
    var sr = 0

    nums.indices.foreach(i => {
      val x = nums(i)
      lastX2(Math.floorMod(x * 2, k)) = i
      sr = Math.floorMod(sr + x, k)

      val r = i + 1

      if (lastPos(sr) == r) {
        var j = 0
        var stop = false

        while (j < firstSum.length && !stop) {
          val sl = firstSum(j)
          val l = firstPos(sl)

          if (r - l <= ans) stop = true
          else {
            val idx = Math.floorMod(sr - sl, k)

            if (lastX2(idx) >= l) ans = r - l
          }

          j += 1
        }
      }
    })

    ans
  }
}
