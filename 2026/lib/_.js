export async function* stdIn() {
	for await (const bytes of process.stdin) {
		yield* bytes;
	}
}
