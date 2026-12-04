import { readFileSync } from 'node:fs';
import { join } from 'node:path';

/**
 * Reads the tests' own data, from the data folder. The tests keep their own
 * copy, versioned with them, so a change to the application's seed data never
 * breaks a test.
 */
export function data<T>(name: string): T {
  return JSON.parse(readFileSync(join(import.meta.dirname, 'data', `${name}.json`), 'utf8')) as T;
}
