package lib

class IntcodeComputer(code: Iterable[Int]) {

	var n = code.to(collection.mutable.ArrayBuffer)
	var i = 0
	var halted = false

	def step(input: Int = 0): Option[Int] =
		var output: Option[Int] = None
		n(i) match
		case 1 =>
			n(n(i+3)) = n(n(i+1)) + n(n(i+2))
			i += 4
		case 2 =>
			n(n(i+3)) = n(n(i+1)) * n(n(i+2))
			i += 4
		case 3 =>
			n(n(i+1)) = input
			i += 2
		case 4 =>
			output = Some(n(n(i+1)))
			i += 2
		case 5 =>
			i = if (n(n(i+1)) != 0) n(n(i+2)) else i+3
		case 6 =>
			i = if (n(n(i+1)) == 0) n(n(i+2)) else i+3
		case 99 =>
			halted = true
		output
	
	def run(): Unit =
		while(!halted)
			step()

	def original(): IntcodeComputer =
		IntcodeComputer(code)
	
}
