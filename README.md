# Application

An application made with OfficeAssistant, from [OfficeTemplate](https://github.com/officefloor/OfficeTemplate).
It runs on AWS through OfficeCloud: its back end on Lambda, and its front end through CloudFront.

See [AGENTS.md](AGENTS.md) for how it is laid out.

## Why

AI is taking over much of the work junior developers once learned on, so fewer of them get the chance to gain experience.
AI also brings down what custom software costs to build.
OfficeAssistant aims to make custom software affordable for small businesses, a market that could rarely pay for it before.
A bigger market means more work where junior developers can help small businesses with their IT, and gain experience doing it.

## Building

Needs Java 17 or later, Maven, Node 22, pnpm, and [AWS Emulator](https://github.com/aws/aws-emulator): installed on Linux, or else Docker, which runs it.

```bash
(cd tests && pnpm install --frozen-lockfile && pnpm exec playwright install chromium)
mvn install
```

This builds the front end and the back end, then runs the black box tests against the application running locally on AWS Emulator, with the tests' own data from `tests/data`.

## Trying it

```bash
./run-local
```

It runs at https://localhost:8443 on AWS Emulator, with the seed data from `seed`, until Ctrl+C is pressed. The emulator is kept running, so the next run starts quickly.
From an IDE, run `net.officefloor.build.run.RunLocally` in the `app` module, once built, to run it the same way, with `-Dofficebuild.debug=5005` to attach a debugger.
OfficeAssistant runs it the same way, for the person to try each change.

## Licence

Apache 2.0. See [LICENSE.txt](LICENSE.txt).
