package com.anumhosen.markdownreader.service

import android.content.Context
import android.net.Uri
import androidx.documentfile.provider.DocumentFile
import com.anumhosen.markdownreader.model.FileNode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * Service for handling Storage Access Framework (SAF) folder tree crawling
 * and file reading operations asynchronously on Dispatchers.IO.
 */
object DocumentTreeParser {

    /**
     * Recursively parses a document tree from a SAF Uri directory.
     * Returns the root FileNode with all nested children populated.
     */
    suspend fun parseTree(context: Context, treeUri: Uri): FileNode? = withContext(Dispatchers.IO) {
        val rootDoc = DocumentFile.fromTreeUri(context, treeUri) ?: return@withContext null
        return@withContext parseDocumentFile(rootDoc)
    }

    private fun parseDocumentFile(documentFile: DocumentFile): FileNode {
        val name = documentFile.name ?: "Unknown Document"
        val uri = documentFile.uri
        val isDirectory = documentFile.isDirectory

        if (!isDirectory) {
            return FileNode(
                name = name,
                uri = uri,
                isDirectory = false,
                children = emptyList(),
                size = documentFile.length(),
                mimeType = documentFile.type
            )
        }

        val childNodes = mutableListOf<FileNode>()
        val files = documentFile.listFiles()
        for (file in files) {
            // Include readable files and subdirectories
            childNodes.add(parseDocumentFile(file))
        }

        // Sort: Directories first, then alphabetically
        val sortedChildren = childNodes.sortedWith(
            compareByDescending<FileNode> { it.isDirectory }
                .thenBy { it.name.lowercase() }
        )

        return FileNode(
            name = name,
            uri = uri,
            isDirectory = true,
            children = sortedChildren,
            mimeType = documentFile.type
        )
    }

    /**
     * Reads text content asynchronously from a document Uri.
     */
    suspend fun readTextFromUri(context: Context, uri: Uri): String = withContext(Dispatchers.IO) {
        try {
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                BufferedReader(InputStreamReader(inputStream, Charsets.UTF_8)).use { reader ->
                    reader.readText()
                }
            } ?: ""
        } catch (e: Exception) {
            e.printStackTrace()
            "⚠️ Error loading document content:\n${e.localizedMessage}"
        }
    }
}
