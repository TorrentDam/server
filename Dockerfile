FROM eclipse-temurin:25-jre-noble
COPY ./out/server/jvm/assembly.dest/out.jar /opt/torrentdam/server.jar
ENTRYPOINT ["java", \
            "-Dcats.effect.tracing.mode=none", \
            "--add-exports", "java.base/jdk.internal.vm=ALL-UNNAMED", \
            "-XX:+UnlockExperimentalVMOptions", \
            "-XX:+UseCompactObjectHeaders", \
            "-jar", \
            "/opt/torrentdam/server.jar"]
