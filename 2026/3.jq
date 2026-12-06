def pairs: range(length) as $i | range($i + 1; length) as $j | [.[$i], .[$j]];

[inputs | indices("#")]
| . as $vertices
| [
	range(length - 1) as $r
	| .[$r]
	| pairs
	| select(. - ($vertices[$r + .[1] - .[0]] // []) == [])
]
| length, "used JS for part two"
