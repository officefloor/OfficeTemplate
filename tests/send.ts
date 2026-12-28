import { createHash } from 'node:crypto';

/**
 * Options to send a body to the back end, as JSON, such as
 * <code>request.post('/api/notes', send({ text: 'new' }))</code>. CloudFront
 * signs each request to the back end, which needs the SHA 256 of its body, so
 * a POST or PUT without it is refused. AWS refuses a DELETE with a body, so
 * send one without this, such as <code>request.delete('/api/notes/1')</code>.
 */
export function send(data: unknown) {
  const body = JSON.stringify(data);
  return {
    headers: {
      'content-type': 'application/json',
      'x-amz-content-sha256': createHash('sha256').update(body).digest('hex')
    },
    data: body
  };
}
