package com.anumhosen.markdownreader.ui.components

import android.content.Context
import android.text.method.LinkMovementMethod
import android.util.TypedValue
import android.widget.TextView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.anumhosen.markdownreader.service.MarkdownMathPreprocessor
import io.noties.markwon.Markwon
import io.noties.markwon.ext.latex.JLatexMathPlugin
import io.noties.markwon.ext.strikethrough.StrikethroughPlugin
import io.noties.markwon.ext.tables.TablePlugin
import io.noties.markwon.ext.tasklist.TaskListPlugin
import io.noties.markwon.inlineparser.MarkwonInlineParserPlugin

/**
 * Native Compose wrapper for Markwon Markdown & KaTeX LaTeX rendering using AndroidView.
 * Supports $$...$$, $...$, \[...\], \(...\) math delimiters, GFM Tables, Task Lists, and Codeblocks.
 */
@Composable
fun MarkdownViewer(
    markdownContent: String,
    fontSizeSp: Float,
    isDarkTheme: Boolean,
    modifier: Modifier = Modifier
) {
    val textColor = MaterialTheme.colorScheme.onBackground.toArgb()
    val scrollState = rememberScrollState()

    // Preprocess math delimiters for LaTeX formulas
    val processedContent = remember(markdownContent) {
        MarkdownMathPreprocessor.processDelimiters(markdownContent)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        AndroidView(
            factory = { context ->
                TextView(context).apply {
                    movementMethod = LinkMovementMethod.getInstance()
                }
            },
            update = { textView ->
                textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, fontSizeSp)
                textView.setTextColor(textColor)

                val markwon = createMarkwonInstance(textView.context, fontSizeSp)
                markwon.setMarkdown(textView, processedContent)
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

private fun createMarkwonInstance(context: Context, fontSizeSp: Float): Markwon {
    val pxSize = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_SP,
        fontSizeSp,
        context.resources.displayMetrics
    )

    // Scale equation font size by 35% for clear, legible LaTeX formulas
    val mathTextSize = pxSize * 1.35f

    return Markwon.builder(context)
        .usePlugin(MarkwonInlineParserPlugin.create())
        .usePlugin(TablePlugin.create(context))
        .usePlugin(StrikethroughPlugin.create())
        .usePlugin(TaskListPlugin.create(context))
        .usePlugin(
            JLatexMathPlugin.create(
                mathTextSize,
                JLatexMathPlugin.BuilderConfigure { builder ->
                    builder.inlinesEnabled(true)
                }
            )
        )
        .build()
}
