package org.bluej.android.compiler

import org.eclipse.jdt.internal.compiler.batch.Main
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter

data class CompileResult(val success: Boolean, val message: String)

/**
 * On-device ECJ compiler wrapper.
 * This compiles Java source to JVM .class files. It does not execute them.
 */
class EcjCompiler {
    fun compile(sources: List<File>, outputDir: File): CompileResult {
        if (sources.isEmpty()) return CompileResult(false, "No Java source files selected.")
        outputDir.mkdirs()
        val log = StringWriter()
        val args = mutableListOf(
            "-proc:none",
            "-encoding", "UTF-8",
            "-source", "1.8",
            "-target", "1.8",
            "-d", outputDir.absolutePath
        )
        args.addAll(sources.map { it.absolutePath })
        return try {
            val compiler = Main(PrintWriter(log), PrintWriter(log), false, null, null)
            val ok = compiler.compile(args.toTypedArray())
            CompileResult(ok, log.toString().ifBlank {
                if (ok) "Compilation successful. Class files written to ${outputDir.absolutePath}"
                else "Compilation failed."
            })
        } catch (t: Throwable) {
            CompileResult(false, "Compiler error: ${t.javaClass.simpleName}: ${t.message}\n${log}")
        }
    }
}
