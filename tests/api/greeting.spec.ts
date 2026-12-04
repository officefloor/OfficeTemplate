import { expect, test } from '@playwright/test';

import { data } from '../data';

const expected = data<{ message: string }>('greeting');

test('the greeting is given', async ({ request }) => {
  const response = await request.get('/api/greeting');
  expect(response.status()).toBe(200);
  expect(await response.json()).toEqual(expected);
});
