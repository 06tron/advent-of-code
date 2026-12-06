import scala.io.Source

object Day1 {

	// stdin: BufferedSource, getLines(): Iterator[String]
	val input = Source.stdin.getLines().map(_.toInt).toArray

	def requiredFuel(mass: Int): Int =
		mass / 3 - 2

	def adjustedFuel(mass: Int): Int =
		val extraMass = requiredFuel(mass)
		if (extraMass > 0) extraMass + adjustedFuel(extraMass) else 0

	def main(args: Array[String]): Unit =
		println(input.map(requiredFuel).sum)
		println(input.map(adjustedFuel).sum)

}
