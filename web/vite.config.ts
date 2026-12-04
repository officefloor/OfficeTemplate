import { tanstackRouter } from '@tanstack/router-plugin/vite';
import react from '@vitejs/plugin-react';
import officecloud from '@officefloor/officecloud-vite';
import { defineConfig } from 'vite';

export default defineConfig({
  plugins: [
    // Makes the route tree, src/routeTree.gen.ts, from the pages in src/routes
    tanstackRouter({ target: 'react', autoCodeSplitting: true }),
    react(),
    // Describes the front end's infrastructure for OfficeCloud
    officecloud()
  ],
  server: {
    // While developing, the back end runs locally on https://localhost:8443
    proxy: { '/api': { target: 'https://localhost:8443', secure: false } }
  }
});
