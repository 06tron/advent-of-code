import scala.io.Source

object Day8 {

	val input: String = Source.stdin.mkString.trim

	def main(args: Array[String]): Unit = {

		val width: Int = 25
		val height: Int = 6
		val layerSize: Int = width * height
		val numLayers: Int = input.length / layerSize
		val layers: Array[String] = new Array[String](numLayers)
		var minZero: Int = layerSize
		// Note: layers(0) is null before the loop; relies on at least one layer having < layerSize zeros.
		var checkLayer: String = layers(0)
		for (i <- layers.indices) {
			layers(i) = input.substring(layerSize * i, layerSize * (i + 1))
			var count: Int = 0
			for (j <- layers(i).indices) {
				if (layers(i).charAt(j) == '0') {
					count += 1
				}
			}
			if (count < minZero) {
				minZero = count
				checkLayer = layers(i)
			}
		}
		var count1, count2: Int = 0
		for (j <- checkLayer.indices) {
			if (checkLayer.charAt(j) == '1') {
				count1 += 1
			} else if (checkLayer.charAt(j) == '2') {
				count2 += 1
			}
		}
		println("first half: " + (count1 * count2))

		val output: Array[Array[Int]] = new Array[Array[Int]](height)
		for (i <- output.indices) {
			output(i) = new Array[Int](width)
		}

		for (i <- layers.indices.reverse) {
			for (j <- layers(i).indices) {
				val color: Int = layers(i).charAt(j).asDigit
				if (color != 2) {
					output(j / width)(j % width) = color
				}
			}
		}

		for (i <- output.indices) {
			println(output(i).mkString(""))
		}

	}

}
