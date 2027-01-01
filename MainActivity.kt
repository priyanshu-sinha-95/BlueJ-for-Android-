package org.bluej.android

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import org.bluej.android.compiler.EcjCompiler
import java.io.File

class MainActivity : Activity() {
    private lateinit var output: TextView
    private lateinit var source: TextView
    private lateinit var projectDir: File

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "BlueJ for Android"
        projectDir = File(filesDir, "projects/FirstProject").apply { mkdirs() }
        buildUi()
    }

    private fun buildUi() {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 18)
            setBackgroundColor(0xFFF3F6FA.toInt())
        }
        val heading = TextView(this).apply {
            text = "BlueJ for Android"
            textSize = 24f
            setTextColor(0xFF173D69.toInt())
            gravity = Gravity.CENTER_VERTICAL
        }
        val subtitle = TextView(this).apply {
            text = "Java project workspace · Alpha 0.1.0"
            textSize = 13f
            setTextColor(0xFF526579.toInt())
        }
        source = TextView(this).apply {
            text = """
                public class Main {
                    public static void main(String[] args) {
                        System.out.println("Hello from BlueJ for Android!");
                    }
                }
            """.trimIndent()
            textSize = 14f
            typeface = android.graphics.Typeface.MONOSPACE
            setTextIsSelectable(true)
            setPadding(14, 14, 14, 14)
            setBackgroundColor(0xFFFFFFFF.toInt())
        }
        val note = TextView(this).apply {
            text = "Starter workspace preview. The source editor and JVM execution engine are still under development."
            textSize = 12f
            setTextColor(0xFF526579.toInt())
        }
        val compile = Button(this).apply {
            text = "Compile Java source"
            setOnClickListener { compileSource() }
        }
        output = TextView(this).apply {
            text = "Build output will appear here."
            textSize = 13f
            typeface = android.graphics.Typeface.MONOSPACE
            setPadding(12, 12, 12, 12)
            setBackgroundColor(0xFFE5EBF2.toInt())
        }
        page.addView(heading)
        page.addView(subtitle)
        page.addView(gap(14))
        page.addView(TextView(this).apply { text = "Main.java"; textSize = 16f })
        page.addView(source, LinearLayout.LayoutParams(-1, 260))
        page.addView(note)
        page.addView(compile)
        page.addView(output, LinearLayout.LayoutParams(-1, -2))
        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
    }

    private fun compileSource() {
        val javaFile = File(projectDir, "Main.java")
        javaFile.writeText(source.text.toString())
        val result = EcjCompiler().compile(listOf(javaFile), File(projectDir, "bin"))
        output.text = result.message
        if (result.success) {
            Toast.makeText(this, "Compilation successful", Toast.LENGTH_SHORT).show()
        }
    }

    private fun gap(height: Int) = TextView(this).apply { this.height = height }
}
