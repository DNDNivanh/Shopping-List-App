package com.cartlab.app.ui.components

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.core.content.FileProvider
import java.io.File

@Composable
fun rememberCameraLauncher(
    context: Context,
    onImageCaptured: (Uri) -> Unit
): Pair<() -> Unit, Uri?> {
    val imageFile = remember {
        File(context.cacheDir, "camera_photo_${System.currentTimeMillis()}.jpg")
    }
    val imageUri = remember {
        FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            imageFile
        )
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            onImageCaptured(imageUri)
        }
    }

    return Pair({ launcher.launch(imageUri) }, imageUri)
}
