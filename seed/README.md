# Seed data

The data the application starts with when run locally, loaded afresh on each start, so every try begins the same way.
It is never deployed. The live application starts empty, apart from its first administrator.

Each part of the application that holds data keeps its seed data in a folder of its own here, once the part is added:

| Folder | Holds |
| --- | --- |
| `store` | The key value store: `store/<table>.json`, each key with its fields, all text, such as `{ "order-1": { "status": "paid", "total": "12.50" } }`. A table with no file starts empty |
| `database` | The database: `database/*.sql`, loaded after its migrations in the order of their names, each file whole or not at all, such as `1-customers.sql`. It only adds rows, never changes the tables |
| `users` | The users who can sign in: `users/<user pool>.json`, each user name with its password and groups, such as `{ "alice": { "password": "try-it-locally", "groups": [ "admin" ] } }`. Each group must be one of the application's roles |

Once live, the seed data in `store` keeps every field and key already on `main`, never removing one, so it shows the shape of the data that is live. The seed data in `database` keeps matching the migrations, with a row without each column added later. See Changing what is kept in `AGENTS.md`.

Seed passwords are only for trying the application on this computer, never a real person's.

If seed data does not load, running the application fails with `seed_not_loaded`, naming the file and what is wrong.
The black box tests keep their own copy in `tests/data`, in the same folders, loaded in place of this.
