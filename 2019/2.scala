//> using file ./lib/_.scala

import util.boundary, boundary.break

object Day2 {

	val input: Array[Int] =
		io.Source.stdin.mkString.trim.split(",").map(_.toInt)

	def main(args: Array[String]): Unit =
		var comp = lib.IntcodeComputer(input)
		comp.n(1) = 12
		comp.n(2) = 2
		comp.run()
		println(comp.n(0))
		boundary:
			for (i <- 0 to 99)
				for (j <- 0 to 99)
					comp = comp.original()
					comp.n(1) = i
					comp.n(2) = j
					comp.run()
					if (comp.n(0) == 19690720)
						println(100 * i + j)
						break()

}
