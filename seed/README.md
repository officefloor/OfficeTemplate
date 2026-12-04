# Seed data

The data the application starts with when run locally, loaded afresh on each start, so every try begins the same way.
It is never deployed. The live application starts empty, apart from its first administrator.

Each part of the application that holds data, such as sign in, a database or storage, keeps its seed data here once it is added.
The black box tests keep their own copy in `tests/data`.
