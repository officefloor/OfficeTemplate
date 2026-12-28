// Calls to the back end's API, each under /api

export type Greeting = { message: string };

async function get<T>(path: string): Promise<T> {
  const response = await fetch(path, { headers: { Accept: 'application/json' } });
  if (!response.ok) {
    throw new Error(`${path} answered ${response.status}`);
  }
  return (await response.json()) as T;
}

/**
 * Sends a body to the back end, as JSON, answering what it responds with, or
 * nothing for 204. CloudFront signs each request to the back end, which needs
 * the SHA 256 of its body, so a POST or PUT without it is refused.
 */
export async function send<T>(method: 'POST' | 'PUT' | 'PATCH', path: string, data: unknown): Promise<T> {
  const body = JSON.stringify(data);
  const digest = await crypto.subtle.digest('SHA-256', new TextEncoder().encode(body));
  const sha256 = Array.from(new Uint8Array(digest), (byte) => byte.toString(16).padStart(2, '0')).join('');
  const response = await fetch(path, {
    method,
    headers: { Accept: 'application/json', 'content-type': 'application/json', 'x-amz-content-sha256': sha256 },
    body,
    credentials: 'same-origin'
  });
  if (!response.ok) {
    throw new Error(`${path} answered ${response.status}`);
  }
  return (response.status === 204 ? undefined : await response.json()) as T;
}

/**
 * Deletes what is at the path, so the path names all of it, such as
 * <code>/api/notes/1</code>. It has no body, as AWS refuses a DELETE sent to
 * the back end with one.
 */
export async function remove(path: string): Promise<void> {
  const response = await fetch(path, {
    method: 'DELETE',
    headers: { Accept: 'application/json' },
    credentials: 'same-origin'
  });
  if (!response.ok) {
    throw new Error(`${path} answered ${response.status}`);
  }
}

export const greetingQuery = {
  queryKey: ['greeting'],
  queryFn: () => get<Greeting>('/api/greeting')
};
