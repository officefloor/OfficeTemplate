import { randomUUID } from 'node:crypto';
import { mkdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { expect, test as base } from '@playwright/test';

/*
 * Every test imports test and expect from here, never from @playwright/test.
 *
 * When OfficeBuild's check measures how much of a change the tests run, it
 * names a folder in OFFICEBUILD_COVERAGE. Each page then records what it ran of
 * the front end, as Chromium measures it, into that folder. Otherwise nothing
 * is measured.
 */
export const test = base.extend({
  page: async ({ page, baseURL }, use) => {
    const folder = process.env.OFFICEBUILD_COVERAGE;
    if (!folder) {
      await use(page);
      return;
    }
    await page.coverage.startJSCoverage({ resetOnNavigation: false });
    await use(page);
    const origin = baseURL ? new URL(baseURL).origin : null;
    const ran = (await page.coverage.stopJSCoverage()).filter((entry) => !origin || entry.url.startsWith(origin));
    mkdirSync(folder, { recursive: true });
    writeFileSync(join(folder, `frontend-${randomUUID()}.json`), JSON.stringify(ran));
  }
});

export { expect };
