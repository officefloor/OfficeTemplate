import { defineConfig, devices } from '@playwright/test';

/*
 * The application's address is given, so the same tests run against the
 * application running locally and deployed to AWS:
 *
 *   APP_BASE_URL  address of the application
 *   APP_LOCAL     true when local, trusting its self signed certificate
 */
const baseURL = process.env.APP_BASE_URL;
if (!baseURL) {
  throw new Error('Set APP_BASE_URL to the address of the application');
}

export default defineConfig({
  testDir: '.',
  testMatch: ['api/**/*.spec.ts', 'web/**/*.spec.ts'],
  fullyParallel: false,
  workers: 1,
  retries: 0,
  timeout: 30_000,
  reporter: [['list']],
  use: {
    baseURL,
    ignoreHTTPSErrors: process.env.APP_LOCAL === 'true',
    trace: 'retain-on-failure'
  },
  projects: [{ name: 'chromium', use: { ...devices['Desktop Chrome'] } }]
});
