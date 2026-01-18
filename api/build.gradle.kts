plugins { `publishing-environment` }

publishingEnvironment { moduleName = "jdave-api" }

dependencies {
    compileOnly(libs.jspecify)
    implementation(libs.slf4j.api)

    compileOnly(libs.jda)

    compileOnly(libs.checkerframework)
    annotationProcessor(libs.checkerframework)
    compileOnly(libs.checkerframework.qual)

    compileOnly(libs.handle.checker)
    annotationProcessor(libs.handle.checker)
}

tasks.withType<JavaCompile> {
    options.isFork = true
    options.compilerArgs =
        listOf(
            "-processor",
            "org.checkerframework.common.value.ValueChecker",
            "-processor",
            "org.checkerframework.common.reflection.ClassValChecker",
            "-processor",
            "org.checkerframework.checker.handles.HandleChecker",
        )
    options.forkOptions.jvmArgs =
        listOf(
            "--add-exports=jdk.compiler/com.sun.tools.javac.api=ALL-UNNAMED",
            "--add-exports=jdk.compiler/com.sun.tools.javac.code=ALL-UNNAMED",
            "--add-exports=jdk.compiler/com.sun.tools.javac.file=ALL-UNNAMED",
            "--add-exports=jdk.compiler/com.sun.tools.javac.main=ALL-UNNAMED",
            "--add-exports=jdk.compiler/com.sun.tools.javac.model=ALL-UNNAMED",
            "--add-exports=jdk.compiler/com.sun.tools.javac.processing=ALL-UNNAMED",
            "--add-exports=jdk.compiler/com.sun.tools.javac.tree=ALL-UNNAMED",
            "--add-exports=jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED",
            "--add-opens=jdk.compiler/com.sun.tools.javac.comp=ALL-UNNAMED",
        )
}
