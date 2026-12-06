import scala.collection.mutable.ArrayBuffer
import scala.io.Source

object Day16 {

	class Pattern(forIndex: Int) {

		val repeatSeq: ArrayBuffer[Byte] = {
			val buffer = new ArrayBuffer[Byte]()
			for (_ <- 0 to forIndex) {
				buffer += 0
			}
			for (_ <- 0 to forIndex) {
				buffer += 1
			}
			for (_ <- 0 to forIndex) {
				buffer += 0
			}
			for (_ <- 0 to forIndex) {
				buffer += -1
			}
			buffer += buffer.remove(0)
		}

		def get(atIndex: Int): Byte = {
			repeatSeq(atIndex % repeatSeq.length)
		}

	}

	private val readInput: Array[Byte] = {
		Source.stdin.mkString.trim.split("").map(_.toByte)
	}

	def main(args: Array[String]): Unit = {
		// Changed to derive offset from readInput instead of re-reading the input source, since stdin can only be consumed once.
		val offset: Int = readInput.take(7).mkString.toInt
		// Note: offset is unused and the full signal is printed (Part 1 asks for first 8 digits; Part 2 is not implemented).
		println(multiphase(readInput, 100).mkString(","))
	}

	def multiphase(input: Array[Byte], quantity: Int): Array[Byte] = {
		var arr = input
		for (_ <- 0 until quantity) {
			arr = phase(arr)
		}
		arr
	}

	def phase(input: Array[Byte]): Array[Byte] = {
		val output = new Array[Byte](input.length)
		for (i <- input.indices) {
			val patt = new Pattern(i)
			var sum: Int = 0
			for (j <- input.indices) {
				sum += input(j) * patt.get(j)
			}
			output(i) = (sum.abs % 10).toByte
		}
		output
	}


}
