// Calls to the back end's API, each under /api

export type Greeting = { message: string };

async function get<T>(path: string): Promise<T> {
  const response = await fetch(path, { headers: { Accept: 'application/json' } });
  if (!response.ok) {
    throw new Error(`${path} answered ${response.status}`);
  }
  return (await response.json()) as T;
}

export const greetingQuery = {
  queryKey: ['greeting'],
  queryFn: () => get<Greeting>('/api/greeting')
};
