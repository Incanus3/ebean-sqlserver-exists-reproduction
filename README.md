# Ebean SQL Server `exists()` Reproduction

## Prerequisites

- Docker
- Java 17

## Run

```shell
./gradlew test --tests 'reproduction.EbeanExistsSqlServerTest' --rerun-tasks
```

## Expected Result

This reproduces an issue in Ebean 19.2.0. The command intentionally exits nonzero because SQL Server rejects
`select exists(select 1 from exists_reproduction t0)` before Ebean's native `exists()` returns `false` for the empty
table.

It should become green only after an upstream Ebean fix.