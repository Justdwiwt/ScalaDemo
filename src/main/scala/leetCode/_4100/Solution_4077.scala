package leetCode._4100

object Solution_4077 {
  def minInversions(words: Array[String], target: Array[Int]): Int = {
    class Node {
      val son = collection.mutable.Map.empty[Char, Node]
      var pos = -1
    }

    val n = target.length
    val pos = Array.ofDim[Int](n)
    target.zipWithIndex.foreach { case (x, i) => pos(x) = i }

    val root = new Node

    words.zipWithIndex.foreach { case (word, i) =>
      word.foldLeft(root) { (cur, ch) =>
        cur.son.getOrElseUpdate(ch, new Node)
      }.pos = pos(i)
    }

    def inversions(a: Array[Int], b: Array[Int]): Int = {
      var i = 0
      var j = 0
      var inv = 0

      while (i < a.length && j < b.length) {
        if (a(i) > b(j)) {
          inv += a.length - i
          j += 1
        } else i += 1
      }
      inv
    }

    var ans = 0

    def dfs(node: Node): Array[Int] = {
      val a = node.son.values.map(dfs).toArray
      val m = a.length

      val inv = Array.tabulate(m, m)((i, j) => inversions(a(i), a(j)))

      val u = 1 << m

      val sumInv = Array.tabulate(m) { j =>
        val sInv = Array.ofDim[Int](u)

        (0 until m).foreach { i =>
          val bit = 1 << i
          (0 until bit).foreach(mask => sInv(bit | mask) = sInv(mask) + inv(i)(j))
        }

        sInv
      }

      val f = Array.fill(u)(Int.MaxValue)
      f(0) = 0

      (0 until u).foreach { s =>
        if (f(s) != Int.MaxValue) {
          (0 until m).foreach { j =>
            if ((s & (1 << j)) == 0) {
              val t = s | (1 << j)
              f(t) = math.min(f(t), f(s) + sumInv(j)(s))
            }
          }
        }
      }

      ans += f(u - 1)

      val curPos = node.pos

      val res = a.foldLeft(if (curPos >= 0) Array(curPos) else Array.emptyIntArray) { (acc, sub) =>
        if (curPos >= 0) ans += sub.count(_ < curPos)
        acc ++ sub
      }

      res.sorted
    }

    dfs(root)
    ans
  }
}
