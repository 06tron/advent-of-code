inputs
| split("")
| map({ "r": 0, "o": 1, "y": 2, "g": 3, "b": 4, "v": 5 }[.])
| ., sort_by((6 - .) % 6)
| reduce .[] as $next ({ last: 0, dist: 0 }; {
	last: $next,
	dist: (.dist + $next - .last + if $next > .last then 0 else 6 end)
})
| .dist
