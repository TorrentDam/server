# Build/Test Commands

Mill and the JDK come from the Nix dev shell (`nix develop`, or direnv via
`.envrc`). There is no `./mill` wrapper script; use the `mill` on `PATH`.

```bash
# Compile all modules (JVM, Scala.js, and Scala Native)
mill __.compile

# Run the server (JVM)
mill server.jvm.run

# Build executable server JAR
mill server.jvm.assembly

# Build server native binary (requires clang, provided by nix develop)
mill server.native.nativeLink

# Format code with Scalafmt
mill mill.scalalib.scalafmt.ScalafmtModule/reformatAll __.sources
```

## Project Structure

- **build.mill**: Mill build definition (primary)
- **protocol/**: Protocol message types shared with the web client (`jvm`, `js`, and `native` submodules)
- **server/**: HTTP server entry point (`jvm` and `native` submodules)

Each module has `src/main/scala/`; the server additionally has
`server/src/main/scala-jvm/` and `server/src/main/scala-native/` for
platform-specific sources.
