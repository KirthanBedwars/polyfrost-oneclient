import { defineConfig } from "vite";

export default defineConfig({
	base: "./",
	root: "examples",
	build: {
		rollupOptions: {
			input: {
				main: "./examples/index.html",
				cosmetics: "./examples/cosmetics.html",
				offscreen: "./examples/offscreen-render.html",
			},
		},
	},
	server: {
		proxy: {
			// Lets the cosmetics test bench pull an asset straight from its id.
			// The redirect to storage is followed by the browser, which the storage
			// host allows; going direct fails CORS on the redirect itself.
			"/polyfrost": {
				target: "https://plus.polyfrost.org",
				changeOrigin: true,
				rewrite: path => path.replace(/^\/polyfrost/, ""),
			},
		},
	},
});
