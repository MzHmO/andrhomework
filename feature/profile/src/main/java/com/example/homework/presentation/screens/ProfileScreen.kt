package com.example.homework.presentation.screens

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import android.content.BroadcastReceiver
import android.content.IntentFilter
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.homework.presentation.ProfileViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onNavigateToEdit: () -> Unit,
    viewModel: ProfileViewModel = koinViewModel()
) {
    val profile by viewModel.profileState.collectAsState()
    val context = LocalContext.current
    val downloadingIds = remember { mutableStateListOf<Long>() }

    DisposableEffect(context) {
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context, intent: Intent) {
                if (intent.action == DownloadManager.ACTION_DOWNLOAD_COMPLETE) {
                    val id = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1L)
                    if (downloadingIds.contains(id)) {
                        downloadingIds.remove(id)
                        val dm = ctx.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
                        val downloadedUri = dm.getUriForDownloadedFile(id)
                        if (downloadedUri != null) {
                            val openIntent = Intent(Intent.ACTION_VIEW).apply {
                                setDataAndType(downloadedUri, "application/pdf")
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_GRANT_READ_URI_PERMISSION
                            }
                            try {
                                ctx.startActivity(openIntent)
                            } catch (e: Exception) {
                                Toast.makeText(ctx, "Нет приложения для просмотра PDF", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
            }
        }
        
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            context.registerReceiver(receiver, IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE), Context.RECEIVER_EXPORTED)
        } else {
            context.registerReceiver(receiver, IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE))
        }

        onDispose {
            context.unregisterReceiver(receiver)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                actions = {
                    IconButton(onClick = onNavigateToEdit) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit Profile")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (profile.avatarUri.isNotEmpty()) {
                AsyncImage(
                    model = profile.avatarUri,
                    contentDescription = "Avatar",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Default Avatar",
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = profile.fullName.ifEmpty { "Name not set" },
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = profile.jobTitle.ifEmpty { "Job Title not set" },
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (profile.resumeUrl.isNotEmpty()) {
                Button(
                    onClick = {
                        val id = downloadOrOpenResume(context, profile.resumeUrl)
                        if (id != -1L) {
                            downloadingIds.add(id)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("View Resume")
                }
            } else {
                Text(
                    text = "No resume link provided",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

private fun downloadOrOpenResume(context: Context, url: String): Long {
    try {
        val uri = Uri.parse(url)
        if (url.endsWith(".pdf", ignoreCase = true) && (url.startsWith("http") || url.startsWith("https"))) {
            val request = DownloadManager.Request(uri).apply {
                setTitle("Downloading Resume")
                setDescription("Downloading PDF resume from profile")
                setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "resume.pdf")
                setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI or DownloadManager.Request.NETWORK_MOBILE)
                setAllowedOverMetered(true)
                setAllowedOverRoaming(true)
            }
            val downloadManager = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val id = downloadManager.enqueue(request)
            Toast.makeText(context, "Открытие резюме после загрузки...", Toast.LENGTH_SHORT).show()
            return id
        } else {
            val intent = Intent(Intent.ACTION_VIEW, uri)
            context.startActivity(intent)
            return -1L
        }
    } catch (e: Exception) {
        Toast.makeText(context, "Invalid URL or no handler found", Toast.LENGTH_SHORT).show()
        return -1L
    }
}
