package com.anumhosen.markdownreader.service

/**
 * Normalizes LaTeX math delimiters in Markdown content:
 *   - \[ math \]  -> $$ math $$ (Display block math)
 *   - \( math \)  -> $$ math $$ (Inline math)
 *   - $ math $   -> $$ math $$ (Single-dollar inline math)
 *
 * Ensures all math formulas (e.g. Maxwell's equations, vectors, Greek letters \phi, \vec{A})
 * render natively as vector LaTeX equations via Markwon JLatexMath.
 */
object MarkdownMathPreprocessor {

    fun processDelimiters(rawMarkdown: String): String {
        if (rawMarkdown.isEmpty()) return rawMarkdown

        // 1. Replace display block math \[ ... \] with $$ ... $$
        var result = rawMarkdown.replace(Regex("""\\\\\[\s*([\s\S]*?)\s*\\\\\]""")) { match ->
            "\n$$\n${match.groupValues[1].trim()}\n$$\n"
        }.replace(Regex("""\\\[\s*([\s\S]*?)\s*\\\]""")) { match ->
            "\n$$\n${match.groupValues[1].trim()}\n$$\n"
        }

        // 2. Replace inline math \( ... \) with $$ ... $$
        result = result.replace(Regex("""\\\\\(\s*([\s\S]*?)\s*\\\\\)""")) { match ->
            " $$ ${match.groupValues[1].trim()} $$ "
        }.replace(Regex("""\\\(\s*([\s\S]*?)\s*\\\)""")) { match ->
            " $$ ${match.groupValues[1].trim()} $$ "
        }

        // 3. Replace single-dollar inline math $ math $ with $$ math $$
        // Matches $ math $ (excluding $$ double dollars or newlines)
        result = result.replace(Regex("""(?<!\$)\$([^\$\n]+?)\$(?!\$)""")) { match ->
            " $$ ${match.groupValues[1].trim()} $$ "
        }

        return result
    }
}
