plugins {
    id("base")
}

val dist = tasks.register<Sync>("dist") {
    into(layout.buildDirectory.dir("dist"))
    from("src")
    from(project(":compose").tasks.named("wasmJsBrowserDistribution")) {
        exclude("**/*.html")
    }
}

tasks.assemble.configure { dependsOn(dist) }