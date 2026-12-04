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
