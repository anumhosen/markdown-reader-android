package com.anumhosen.markdownreader.ui

import android.content.pm.ActivityInfo
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.anumhosen.markdownreader.model.FileNode
import com.anumhosen.markdownreader.service.DocumentTreeParser
import com.anumhosen.markdownreader.service.RecentItem
import com.anumhosen.markdownreader.service.RecentStorageManager
import com.anumhosen.markdownreader.ui.components.HomeScreenWelcome
import com.anumhosen.markdownreader.ui.components.LeftDrawerExplorer
import com.anumhosen.markdownreader.ui.components.MarkdownViewer
import com.anumhosen.markdownreader.ui.components.RightDrawerSettings
import com.anumhosen.markdownreader.ui.theme.MarkdownReaderTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onToggleFullscreen: (Boolean) -> Unit,
    onSetOrientation: (Int) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // State Variables
    val systemDark = isSystemInDarkTheme()
    var isDarkTheme by remember { mutableStateOf(systemDark) }
    var fontSizeSp by remember { mutableFloatStateOf(16f) }
    var isFullscreen by remember { mutableStateOf(true) }
    var requestedOrientation by remember { mutableIntStateOf(ActivityInfo.SCREEN_ORIENTATION_SENSOR) }

    var leftDrawerOpen by remember { mutableStateOf(false) }
    var rightDrawerOpen by remember { mutableStateOf(false) }

    var rootFileNode by remember { mutableStateOf<FileNode?>(null) }
    var selectedFileNode by remember { mutableStateOf<FileNode?>(null) }
    var markdownContent by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    var recentItems by remember { mutableStateOf(RecentStorageManager.getRecentItems(context)) }

    val refreshRecents = {
        recentItems = RecentStorageManager.getRecentItems(context)
    }

    // Scroll Behavior: Hide TopAppBar on scroll for maximum viewing area
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    // SAF Activity Result Launchers
    val folderPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocumentTree()
    ) { uri: Uri? ->
        if (uri != null) {
            isLoading = true
            scope.launch {
                val parsed = DocumentTreeParser.parseTree(context, uri)
                rootFileNode = parsed
                if (parsed != null) {
                    RecentStorageManager.addRecentItem(context, parsed.name, uri, isDirectory = true)
                    refreshRecents()
                }
                isLoading = false
                leftDrawerOpen = true
            }
        }
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            isLoading = true
            scope.launch {
                val name = uri.lastPathSegment ?: "Document.md"
                selectedFileNode = FileNode(name = name, uri = uri, isDirectory = false)
                markdownContent = DocumentTreeParser.readTextFromUri(context, uri)
                RecentStorageManager.addRecentItem(context, name, uri, isDirectory = false)
                refreshRecents()
                isLoading = false
            }
        }
    }

    // Function to load file selected from explorer
    val handleFileSelection: (FileNode) -> Unit = { node ->
        if (!node.isDirectory) {
            selectedFileNode = node
            leftDrawerOpen = false
            isLoading = true
            scope.launch {
                markdownContent = DocumentTreeParser.readTextFromUri(context, node.uri)
                RecentStorageManager.addRecentItem(context, node.name, node.uri, isDirectory = false)
                refreshRecents()
                isLoading = false
            }
        }
    }

    // Function to handle clicking a Recent Item
    val handleRecentItemClick: (RecentItem) -> Unit = { item ->
        val uri = item.toUri()
        isLoading = true
        scope.launch {
            if (item.isDirectory) {
                val parsed = DocumentTreeParser.parseTree(context, uri)
                rootFileNode = parsed
                if (parsed != null) {
                    leftDrawerOpen = true
                }
            } else {
                selectedFileNode = FileNode(name = item.name, uri = uri, isDirectory = false)
                markdownContent = DocumentTreeParser.readTextFromUri(context, uri)
            }
            RecentStorageManager.addRecentItem(context, item.name, uri, item.isDirectory)
            refreshRecents()
            isLoading = false
        }
    }

    MarkdownReaderTheme(darkTheme = isDarkTheme) {
        Scaffold(
            modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (selectedFileNode != null) Icons.Default.Description else Icons.Default.FolderOpen,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = selectedFileNode?.name ?: rootFileNode?.name ?: "Markdown Reader",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { leftDrawerOpen = !leftDrawerOpen }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Toggle Explorer"
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            isFullscreen = !isFullscreen
                            onToggleFullscreen(isFullscreen)
                        }) {
                            Icon(
                                imageVector = if (isFullscreen) Icons.Default.FullscreenExit else Icons.Default.Fullscreen,
                                contentDescription = "Toggle Fullscreen"
                            )
                        }
                        IconButton(onClick = { rightDrawerOpen = !rightDrawerOpen }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Toggle Settings"
                            )
                        }
                    },
                    scrollBehavior = scrollBehavior,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Main Content View
                when {
                    isLoading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Parsing document...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    markdownContent != null -> {
                        MarkdownViewer(
                            markdownContent = markdownContent!!,
                            fontSizeSp = fontSizeSp,
                            isDarkTheme = isDarkTheme
                        )
                    }

                    else -> {
                        HomeScreenWelcome(
                            onOpenFolderClick = { folderPickerLauncher.launch(null) },
                            onOpenFileClick = {
                                filePickerLauncher.launch(
                                    arrayOf("text/*", "application/octet-stream", "*/*")
                                )
                            },
                            recentItems = recentItems,
                            onRecentItemClick = handleRecentItemClick
                        )
                    }
                }

                // Overlay Backdrop for Drawers
                if (leftDrawerOpen || rightDrawerOpen) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.4f))
                            .clickable {
                                leftDrawerOpen = false
                                rightDrawerOpen = false
                            }
                    )
                }

                // Left Panel Drawer (Explorer)
                AnimatedVisibility(
                    visible = leftDrawerOpen,
                    enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(),
                    exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut(),
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    LeftDrawerExplorer(
                        rootNode = rootFileNode,
                        selectedFileUri = selectedFileNode?.uri,
                        onFileSelected = handleFileSelection,
                        onOpenFolderClick = {
                            leftDrawerOpen = false
                            folderPickerLauncher.launch(null)
                        }
                    )
                }

                // Right Panel Drawer (Settings)
                AnimatedVisibility(
                    visible = rightDrawerOpen,
                    enter = slideInHorizontally(initialOffsetX = { it }) + fadeIn(),
                    exit = slideOutHorizontally(targetOffsetX = { it }) + fadeOut(),
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    RightDrawerSettings(
                        isDarkTheme = isDarkTheme,
                        onDarkThemeChange = { isDarkTheme = it },
                        fontSizeSp = fontSizeSp,
                        onFontSizeChange = { fontSizeSp = it },
                        isFullscreen = isFullscreen,
                        onFullscreenChange = {
                            isFullscreen = it
                            onToggleFullscreen(it)
                        },
                        requestedOrientation = requestedOrientation,
                        onOrientationChange = { mode ->
                            requestedOrientation = mode
                            onSetOrientation(mode)
                        }
                    )
                }
            }
        }
    }
}
