# Changes

The history of each change to the application, written by OfficeAssistant.
Each change has a folder named by when it started, made on the change's own branch:

| File | Holds |
| --- | --- |
| `questions.json` | The questions worked through with the person before building |
| `requirements.json` | The answers, a summary of what is to be built, and who gave them |
| `0001.json`, `0002.json`, ... | Each prompt while prototyping, who gave it, and the AI's response |
| `0001.usage.jsonl`, ... | What the person did while trying each prompt's change |
| `tests.json` | Why the change needs no new test, when it only alters how the application looks or its configuration, written at the release |
| `release.json` | The AI's summary of the change, written at the release |
| `security.json` | The security check's attack on each endpoint, signed out and as each seed user's role, what it found, and that each is fixed, with the test repeating its attack |
| `security-found.json` | What the security tools found below the severity that must be fixed, kept for a later change |
| `quality.json` | How much of the change the tests run: of the lines of code it adds or changes, how many the tests run, for the back end and the front end each. Recorded by OfficeAssistant at the release |

A change's folder on `main` means the change was released.
