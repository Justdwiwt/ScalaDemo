package leetCode._4100

object Solution_4080 {
  class BusBooking(_n: Int) {

    private val times = Array.fill(_n + 1)(Array.fill(4)(0))
    private var totalTime = 0
    private var bookedNum = 0

    def toggle(seat: String): Unit = {
      val row = seat.substring(1).toInt
      val col = seat.charAt(0) - 'A'
      val rowTimes = times(row)

      if (rowTimes(col) == 0) {
        val time =
          if ((col == 0 && rowTimes(1) > 0) ||
            (col == 3 && rowTimes(2) > 0)) 3
          else 1

        totalTime += time
        rowTimes(col) = time
        bookedNum += 1
      } else {
        totalTime -= rowTimes(col)
        rowTimes(col) = 0
        bookedNum -= 1
      }
    }

    def getTotalTime: Int = {
      totalTime
    }

    def getMinTime: Int = {
      bookedNum
    }

  }
}
