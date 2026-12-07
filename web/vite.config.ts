import { tanstackRouter } from '@tanstack/router-plugin/vite';
import react from '@vitejs/plugin-react';
import officecloud from '@officefloor/officecloud-vite';
import { defineConfig } from 'vite';

// Node's, which runs this file, as the front end's types are the browser's
declare const process: { env: Record<string, string | undefined> };

export default defineConfig({
  plugins: [
    // Makes the route tree, src/routeTree.gen.ts, from the pages in src/routes
    tanstackRouter({ target: 'react', autoCodeSplitting: true }),
    react(),
    // Describes the front end's infrastructure for OfficeCloud
    officecloud()
  ],
  // Source maps only when OfficeBuild measures what the tests run, so they lead back to the code, never deployed
  build: { sourcemap: process.env.OFFICEBUILD_COVERAGE ? 'hidden' : false },
  server: {
    // While developing, the back end runs locally on https://localhost:8443
    proxy: { '/api': { target: 'https://localhost:8443', secure: false } }
  }
});
