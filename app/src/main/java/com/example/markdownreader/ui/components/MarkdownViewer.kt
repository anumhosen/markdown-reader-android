package com.example.markdownreader.ui.components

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import io.noties.markwon.Markwon
import io.noties.markwon.ext.latex.JLatexMathPlugin
import io.noties.markwon.inlineparser.MarkwonInlineParserPlugin

/**
 * Native Compose wrapper for Markwon Markdown & KaTeX LaTeX rendering using AndroidView.
 * Operates without WebViews for maximum performance and low memory consumption.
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
                markwon.setMarkdown(textView, markdownContent)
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

    return Markwon.builder(context)
        .usePlugin(MarkwonInlineParserPlugin.create())
        .usePlugin(
            JLatexMathPlugin.create(
                pxSize,
                JLatexMathPlugin.BuilderConfigure { builder ->
                    builder.inlinesEnabled(true)
                }
            )
        )
        .build()
}
