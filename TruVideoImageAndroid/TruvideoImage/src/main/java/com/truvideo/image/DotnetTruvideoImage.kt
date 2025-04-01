package com.truvideo.image

import android.content.Context
import android.content.Intent
import androidx.startup.AppInitializer
import com.truvideo.sdk.image.TruvideoSdkImageInitializer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File

class DotnetTruvideoImage {
    companion object {
        var mainCallback: ImageCallback? = null

        @JvmStatic
        fun getResultPath(context: Context, name: String, imageCallback: ImageCallback) {
            // get result path with dynamic name
            var outputPath = File("${context.filesDir}/${name}").path
            imageCallback.onSuccess(outputPath)
        }

        @JvmStatic
        fun editImage(
            context: Context,
            inputPath: String,
            outputPath: String,
            imageCallback: ImageCallback
        ) {
            CoroutineScope(Dispatchers.Main).launch {
                AppInitializer.getInstance(context.applicationContext)
                    .initializeComponent(TruvideoSdkImageInitializer::class.java)
                mainCallback = imageCallback
                val intent = Intent(context.applicationContext, ImageActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK
                }
                context.applicationContext.startActivity(
                    intent.putExtra("inputPath", inputPath).putExtra("outputPath", outputPath)
                )
            }
        }

    }

}