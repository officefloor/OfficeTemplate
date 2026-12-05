# Seed data

The data the application starts with when run locally, loaded afresh on each start, so every try begins the same way.
It is never deployed. The live application starts empty, apart from its first administrator.

Each part of the application that holds data keeps its seed data in a folder of its own here, once the part is added:

| Folder | Holds |
| --- | --- |
| `store` | The key value store: `store/<table>.json`, each key with its fields, all text, such as `{ "order-1": { "status": "paid", "total": "12.50" } }`. A table with no file starts empty |

If seed data does not load, running the application fails with `seed_not_loaded`, naming the file and what is wrong.
The black box tests keep their own copy in `tests/data`, in the same folders, loaded in place of this.
