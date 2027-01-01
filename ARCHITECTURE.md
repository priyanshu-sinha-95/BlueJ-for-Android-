# Architecture

```text
Android UI
  ├── Project workspace
  ├── Source editor (planned)
  ├── Class diagram (planned)
  ├── Object bench (planned)
  └── Terminal/debugger (planned)
          |
      Core project model (planned)
          |
  ┌───────┴─────────┐
  ECJ compiler   Java execution engine
  (prototype)    (runtime selection required)
```

## Compiler

`EcjCompiler` invokes Eclipse JDT's batch compiler locally. The initial target is Java 8 bytecode. Compiler output is stored under the app's private project directory.

## Runtime

The runtime is intentionally abstracted behind `JavaExecutionEngine`. Android's ART runtime executes DEX, not ordinary JVM `.class` bytecode. A separate JVM implementation or a carefully designed bytecode translation/runtime approach must be selected and validated. This is an unresolved architecture gate, not a completed feature.

## Security

Future project execution should run with restricted filesystem access, controlled input/output, execution timeouts and cancellation. Never execute untrusted projects with broad app permissions.
