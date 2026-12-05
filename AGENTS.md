# Guide for the AI

Read this before working on the application, and follow it.

The person you are working with is rarely technical.
Speak in plain words, say what you changed and what they can now try.

<!-- officeassistant:change -->
## This change

OfficeAssistant writes this section when each change starts: how to work through the change's questions with the person, and once they are answered, what to build. When it names a change, follow it before the rest of this guide.
<!-- /officeassistant:change -->

## The application

| Folder | Holds |
| --- | --- |
| `app` | The back end, in Java with OfficeFloor, run on AWS Lambda. `Application.java` adds each part the application uses and links each API path to its method |
| `web` | The front end, in TypeScript with React, TanStack Router and TanStack Query, built by Vite. Each page is a file in `src/routes`. Calls to the back end are in `src/api.ts` |
| `tests` | The black box tests, in Playwright: API tests in `api`, page tests in `web`, and their own data in `data`, in the same folders as `seed` |
| `seed` | The data the application starts with when run locally, so the person can try it as their customers would |
| `changes` | The history of each change, in a folder named by when it started. OfficeAssistant writes it. Never change it, except to write the change's `requirements.json` |

Every API path is under `/api`. The front end takes every other path.
The front end and the back end are served from one address, as on AWS, so the front end calls the back end with paths such as `/api/greeting`.

The application records how it is used, naming no one: each page, action, load time and error goes to `/api/alive`, which writes it to the application's log. OfficeCloud's Vite plugin adds this to every page. Never remove it or `/api/alive`.

## Building

Build with OfficeBuild's tools, never by running Maven or pnpm yourself:

* `build` builds the application, and says what failed.
* `check` builds the front end, then the back end, and runs every test.
* `run` runs the application locally, as the person tries it, and `usage` asks what they did in it.

OfficeAssistant runs the application for the person to try, saves each change, and deploys it. Never commit, push or deploy yourself.

## Adding to the application

* Add a part, such as sign in, a database, storage or email, only when the application needs it. Each part adds code and cost.
* Each part comes from OfficeCloud. Add its dependency to `app/pom.xml` without a version, as the platform names every version, and add it in `Application.java`.
* Never add a version of a Java dependency, and never change `officebuild-version`.
* Front end packages are added with pnpm, never npm, at an exact version. Add one only when React and TanStack can not do the job.
* Give each button and other action a `data-action` naming what it does in plain words, such as `data-action="add to cart"`, so how the person uses it is recorded by name. Never put what the person typed or a personal detail in it.
* Never edit `web/src/routeTree.gen.ts`. Vite makes it from `web/src/routes`.
* Never put a secret, password or key in the code or any file. OfficeCloud keeps secrets, and asks the person for them on its own page.

## While prototyping

The person tries each change and says what to change next. Each request refines what the requirements ask for.

* Write no tests. The focus is a working application to try.
* Keep the seed data in `seed` up to date with what the application needs, so every part can be tried. When a change alters how the application keeps its data, change the seed data to fit, in the same change. `seed/README.md` gives its folders.
* After changing the seed data, use `run` to check it loads. If it answers `seed_not_loaded`, correct the file and entry its message names, then run again.
* To learn what the person tried, ask `usage`, such as `filter ispresent(usage) | stats count(*) by usage, prompt`. Each line names the prompt whose change was being tried.
* Change only what the person asked for.

## At the release

OfficeAssistant asks for each stage of the release in turn.

* **Tests.** Write black box tests for the change, from what the person asked for and from what they did while trying it. Test pages by what the person sees, such as a button's name or a field's label, never by how the page is built. Each test reads its data from `tests/data`, never from `seed`, so a change to the seed data never breaks a test. Update existing tests only where the change alters what they test.
* **Clean code.** Make the change again cleanly, from the code before the change, so it passes every test.
* **Security.** Check the code and the running application as a penetration test would, and fix every issue found.
