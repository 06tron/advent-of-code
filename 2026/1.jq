group_by(.) | sort_by(length) | {
  "most common": .[-1][0] * .[-2][0] * .[-3][0],
  "least common": .[0][0] * .[1][0] * .[2][0]
}
