import scala.collection.immutable.HashSet
import scala.collection.mutable.ArrayBuffer
import scala.io.Source

object Day11 {

	private val input: Array[Long] = Source.stdin.mkString.trim.split(",").map(_.toLong)

	case class Panel(row: Int, col: Int)

	def main(args: Array[String]): Unit = {
		var paintedWhite = new HashSet[Panel]
		var paintedBlack = new HashSet[Panel]

		val robot: ComputeInt = new ComputeInt
		val code: Array[Long] = new Array[Long](input.length * 10)
		for (i <- input.indices) {
			code(i) = input(i)
		}
		robot.encode(code)
		var row: Int = 0
		var col: Int = 0
		var direction: Int = 0 // 0 is north, 1 is east, 2 is south, 3 is west
		// Note: start = true runs Part 2 only; Part 1 (start = false, total painted panels) is not printed.
		var start: Boolean = true
		while (!robot.isFinished) {
			var input: Int = 0
			if (paintedWhite.contains(Panel(row, col)) || start) {
				input = 1
			}
			val output: ArrayBuffer[Long] = robot.exe(Array(input))
			if (output(0) == 0) {
				paintedBlack += Panel(row, col)
				paintedWhite -= Panel(row, col)
			} else {
				paintedWhite += Panel(row, col)
				paintedBlack -= Panel(row, col)
			}
			if (output(1) == 1) { // right 90
				direction = (direction + 1) % 4
			} else { // left 90
				direction = (direction + 3) % 4
			}
			if (direction == 0) {
				row -= 1
			} else if (direction == 1) {
				col += 1
			} else if (direction == 2) {
				row += 1
			} else { // == 3
				col -= 1
			}
			start = false
		}
		// Improvement: 0..5 and 0..40 bounds are hardcoded; computing min/max from paintedWhite would work for any input.
		for (r <- 0 to 5) {
			for (c <- 0 to 40) {
				if (paintedWhite.contains(Panel(r, c))) {
					print('#')
				} else print('.')
			}
			println
		}
	}

}
