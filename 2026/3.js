import { stdIn } from './lib/_.js'

const vertices = [[]];
let col = 0;
for await (const byte of stdIn()) {
	if (byte == 0x0A) {
		vertices.push([]);
		col = 0;
		continue;
	}
	if (byte == 0x23) {
		vertices.at(-1).push(col);
	}
	++col;
}
let squares = 0;
for (let r = 0; r < vertices.length - 1; ++r) {
	for (const c of vertices[r]) {
		for (let y = r; y < vertices.length - 1; ++y) {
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
