package lib

import lib.ComputeInt.{op, md}
import scala.collection.immutable.HashMap
import scala.collection.mutable.ArrayBuffer
import scala.compiletime.uninitialized

class ComputeInt:

	private var code: Array[Long] = uninitialized
	private var ptr: Int = 0
	private var finished: Boolean = false
	private var relativeBase: Int = 0

	def this(code: Array[Long]) =
		this()
		encode(code)

	def encode(code: Array[Long]): Unit =
		// Improvement: fixed 2 * code.length buffer can overflow if a program accesses higher memory addresses (a Map or resizable buffer avoids this).
		this.code = new Array[Long](code.length * 2)
		for i <- code.indices do
			this.code(i) = code(i)
		ptr = 0
		finished = false
		relativeBase = 0

	def set(index: Int, value: Long): Unit =
		code(index) = value

	def getCode: Array[Long] = code

	def isFinished: Boolean = finished

	def exe(args: Array[Long]): ArrayBuffer[Long] =

		val output = ArrayBuffer.empty[Long]

		var inputCount = 0

		while ptr < code.length do

			val modes = new Array[Int](ComputeInt.maxInstructionLength)
			for i <- 1 until modes.length do
				modes(i) = (code(ptr).toInt / math.pow(10, i + 1).toInt) % 10

			val opcode: Int = code(ptr).toInt % 100

			if opcode == op("HALT") then
				ptr = 0
				finished = true
				relativeBase = 0
				return output
			else if opcode == op("ADD") then
				code(position(3)) = code(position(1)) + code(position(2))
				ptr += 4
			else if opcode == op("MULT") then
				code(position(3)) = code(position(1)) * code(position(2))
				ptr += 4
			else if opcode == op("INPUT") then
				if inputCount == args.length then return output
				code(position(1)) = args(inputCount)
				inputCount += 1
				ptr += 2
			else if opcode == op("OUTPUT") then
				output += code(position(1))
				ptr += 2
			else if opcode == op("JUMP_T") then
				if code(position(1)) != 0 then
					ptr = code(position(2)).toInt
				else ptr += 3
			else if opcode == op("JUMP_F") then
				if code(position(1)) == 0 then
					ptr = code(position(2)).toInt
				else ptr += 3
			else if opcode == op("LESS") then
				code(position(3)) =
					if code(position(1)) < code(position(2)) then 1 else 0
				ptr += 4
			else if opcode == op("EQUAL") then
				code(position(3)) =
					if code(position(1)) == code(position(2)) then 1 else 0
				ptr += 4
			else if opcode == op("ADJUST") then
				relativeBase += code(position(1)).toInt
				ptr += 2
			else
				println("something went wrong")
				ptr = 0
				relativeBase = 0
				return output

			def position(i: Int): Int =
				if modes(i) == md("POSITION") then
					code(ptr + i).toInt
				else if modes(i) == md("IMMEDIATE") then
					ptr + i
				else if modes(i) == md("RELATIVE") then
					code(ptr + i).toInt + relativeBase
				else
					println("something went wrong")
					-1

		output

object ComputeInt:

	val maxInstructionLength: Int = 4

	val op: HashMap[String, Int] = HashMap(
		"ADD" -> 1,
		"MULT" -> 2,
		"INPUT" -> 3,
		"OUTPUT" -> 4,
		"JUMP_T" -> 5,
		"JUMP_F" -> 6,
		"LESS" -> 7,
		"EQUAL" -> 8,
		"ADJUST" -> 9,
		"HALT" -> 99
	)

	val md: HashMap[String, Int] = HashMap(
		"POSITION" -> 0,
		"IMMEDIATE" -> 1,
		"RELATIVE" -> 2
	)
