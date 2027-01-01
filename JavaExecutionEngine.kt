package org.bluej.android.runtime

import java.io.File

/**
 * Execution boundary for the future JVM/runtime integration.
 *
 * ECJ emits standard JVM .class bytecode. Android's ART does not load .class
 * files directly, so this intentionally remains unimplemented in this alpha.
 * Do not treat compilation success as proof that a program can run.
 */
interface JavaExecutionEngine {
    fun execute(classDirectory: File, mainClass: String, stdin: String = ""): ExecutionResult
}

data class ExecutionResult(
    val started: Boolean,
    val stdout: String,
    val stderr: String,
    val exitCode: Int?
)

class RuntimeNotAvailable : JavaExecutionEngine {
    override fun execute(classDirectory: File, mainClass: String, stdin: String): ExecutionResult =
        ExecutionResult(
            started = false,
            stdout = "",
            stderr = "Java execution is not implemented yet. Android ART cannot directly execute JVM .class files.",
            exitCode = null
        )
}
