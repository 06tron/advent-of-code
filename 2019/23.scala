import scala.collection.mutable.ArrayBuffer
import scala.io.Source

object Day23 {

	private val input: Array[Long] = Source.stdin.mkString.trim.split(",").map(_.toLong)

	private val network: Array[Computer] = new Array[Computer](50)

	case class Computer(var comp: ComputeInt, var queue: ArrayBuffer[Packet])

	case class Packet(x: Long, y: Long, isEmpty: Boolean)

	def main(args: Array[String]): Unit = {
		for (address <- network.indices) {
			network(address) = Computer(new ComputeInt(), new ArrayBuffer[Packet])
		}
		var nat: (Long, Long) = (0, 0)
		for (address <- network.indices) {
			network(address).comp.encode(input)
			network(address).comp.exe(Array(address))
			val output: ArrayBuffer[Long] = network(address).comp.exe(Array(-1))
			var i: Int = 0
			while (i < output.size) {
				val destination: Int = output(i).toInt
				if (destination == 255) {
					nat = (output(i + 1), output(i + 2))
				} else {
					if (i + 2 < output.size) {
						network(destination).queue += Packet(output(i + 1), output(i + 2), isEmpty = false)
					} else {
						network(destination).queue += Packet(0, 0, isEmpty = true)
					}
				}
				i += 3
			}
		}
		// println(network.mkString("\n"))
		var nonIdle: Boolean = true
		// Bug: empty queues are not polled with -1 during the loop, and it prints all NAT packets over 101 rounds instead of stopping on the first repeated Y.
		val limit = 0 to 100
		for (_ <- limit) {
			if (!nonIdle) {
				network(0).queue += Packet(nat._1, nat._2, isEmpty = false)
				println(nat._1 + " " + nat._2)
			}
			nonIdle = false
			for (address <- network.indices) {
				while (network(address).queue.nonEmpty) {
					nonIdle = true
					val packet: Packet = network(address).queue.remove(0)
					if (packet.isEmpty) {
						println(network(address).comp.exe(Array(-1)) + " e")
					} else {
						network(address).comp.exe(Array(packet.x))
						val output: ArrayBuffer[Long] = network(address).comp.exe(Array(packet.y))
						var i: Int = 0
						while (i < output.size) {
							val destination: Int = output(i).toInt
							if (destination == 255) {
								nat = (output(i + 1), output(i + 2))
							} else {
								if (i + 2 < output.size) {
									network(destination).queue += Packet(output(i + 1), output(i + 2), isEmpty = false)
								} else {
									network(destination).queue += Packet(0, 0, isEmpty = true)
								}
							}
							i += 3
						}
					}
				}
			}
		}
	}

}
