async function reduceInput(callbackFn, initialValue) {
	let value = initialValue;
	for await (const buffer of process.stdin) {
		for (const byte of buffer) {
			value = callbackFn(value, byte);
		}
	}
	return value;
}

const vertices = (await reduceInput((acc, byte) => ({
	out: acc.out,
	col: byte == 0x0A
		? (acc.out.push([]), 0)
		: (byte == 0x23 && acc.out.at(-1).push(acc.col), acc.col + 1)
}), { out: [[]], col: 0 })).out;
let squares = 0;
for (let r = 0; r < vertices.length; ++r) {
	for (const c of vertices[r]) {
		for (let y = r; y < vertices.length; ++y) {
			for (let i = 0; i < vertices[y].length; ++i) {
				const x = vertices[y][i];
				if (x <= c) {
					continue;
				}
				const rise = y - r;
				const run = x - c;
				if (y + run >= vertices.length || !vertices[y + run].includes(x - rise)) {
					continue;
				}
				if (!vertices[r + run].includes(c - rise)) {
					continue;
				}
				++squares;
			}
		}
	}
}
console.log(squares);
