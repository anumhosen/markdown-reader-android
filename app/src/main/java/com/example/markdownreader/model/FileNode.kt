package com.anumhosen.markdownreader.model

import android.net.Uri

/**
 * Data model representing a node in the folder/file tree.
 */
data class FileNode(
    val name: String,
    val uri: Uri,
    val isDirectory: Boolean,
    val children: List<FileNode> = emptyList(),
    val size: Long = 0L,
    val mimeType: String? = null
)
