import { expect, test } from '@playwright/test';

import { data } from '../data';

const expected = data<{ message: string }>('greeting');

test('the home page shows the greeting', async ({ page }) => {
  await page.goto('/');
  await expect(page.getByRole('heading', { name: 'Your application' })).toBeVisible();
  await expect(page.getByTestId('greeting')).toHaveText(expected.message);
});

test('a page that does not exist says so', async ({ page }) => {
  await page.goto('/no-such-page');
  await expect(page.getByText('This page does not exist.')).toBeVisible();
});

test('the page records how it is used', async ({ page }) => {
  const recorded = page.waitForResponse((response) => response.url().endsWith('/api/alive'), { timeout: 15000 });
  await page.goto('/');
  await expect(page.getByTestId('greeting')).toHaveText(expected.message);
  const response = await recorded;
  expect(response.status()).toBe(204);
  const sent = response.request().postDataJSON();
  expect(sent.events).toContainEqual({ path: '/', type: 'page' });
});
