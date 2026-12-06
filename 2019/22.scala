import scala.io.Source

object Day22 {

	private val input: Array[String] = Source.stdin.mkString.trim.split("\\n")

	def main(args: Array[String]): Unit = {
		val deck1 = new Deck(119315717514047L)
		println("deck1 " + 0 + ": " + deck1.start + " " + deck1.incr)
		for (c <- 1 to 2) {
			for (i <- input.indices) {
				val str: String = input(i)
				str.charAt(0) match {
					case 'c' => deck1.cut(str.substring(str.indexOf(' ') + 1).toInt)
					case 'd' =>
						if (str == "deal into new stack") {
							deck1.redeal()
						} else {
							deck1.shuffle(str.substring(str.lastIndexOf(' ') + 1).toInt)
						}
				}
			}
			println("deck1 " + c + ": " + deck1.start + " " + deck1.incr)
		}
	}

	class Deck(val size: Long) {

		var start: Long = 0
		var incr: Long = 1

		def shuffle(n: Long): Unit = {
			incr = (incr * n) % size
			start = (start * n) % size
		}

		def redeal(): Unit = {
			incr *= -1
			start = (size - 1) - start
		}

		def cut(n: Long): Unit = {
			if (n < 0) {
				start = (start + n.abs) % size
			} else {
				if (n > start) {
					start += size - n
				} else {
					start -= n
				}
			}
		}

		// Improvement: cardAt scans up to size (~10^14) linearly; Part 2 also needs modular inverse/exponentiation (with BigInt to avoid Long overflow in shuffle).
		def cardAt(index: Long): Long = {
			var i: Long = start
			var card: Long = 0L
			while (card < size) {
				if (i == index) return card
				if (incr > 0) {
					i = (i + incr) % size
				} else {
					if (incr.abs > i) {
						i += incr + size
					} else {
						i += incr
					}
				}
				card += 1
			}
			-1
		}

	}

}
