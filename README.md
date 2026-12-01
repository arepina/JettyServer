# JettyServer

Building and running the server requires JDK 17 or newer. Jetty 12 replaces the
older Jetty 9 dependency; its EE8 adapter preserves the `javax.servlet` handler.

With JDK 17+ and Maven 3.9+ installed, run this from the repository directory:

```sh
mvn test
```

The tests cover HTTP handler compatibility and product similarity filtering.
They do not require the product database or the local MyStem executable.
