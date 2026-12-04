# Application

An application made with OfficeAssistant, from [OfficeTemplate](https://github.com/officefloor/OfficeTemplate).
It runs on AWS through OfficeCloud: its back end on Lambda, and its front end through CloudFront.

See [AGENTS.md](AGENTS.md) for how it is laid out.

## Building

Needs Java 17 or later, Maven, Node 22 and pnpm.

```bash
(cd tests && pnpm install --frozen-lockfile && pnpm exec playwright install chromium)
mvn install
```

This builds the front end and the back end, then runs the black box tests against the application running locally.

## Trying it

```bash
./run-local
```

It runs at https://localhost:8443 until Enter is pressed.

## Licence

Apache 2.0. See [LICENSE.txt](LICENSE.txt).
