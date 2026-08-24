package com.truvideo.image

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.lifecycle.lifecycleScope
import com.google.gson.Gson
import com.truvideo.sdk.image.edit.TruvideoSdkImageEditContract
import com.truvideo.sdk.image.edit.TruvideoSdkImageEditParams
import com.truvideo.sdk.image.edit.TruvideoSdkImageEditResult
//import com.truvideo.sdk.image.ui.edit.activities.edit.TruvideoSdkImageEditContract
//import com.truvideo.sdk.image.ui.edit.activities.edit.TruvideoSdkImageEditParams
import kotlinx.coroutines.launch

class ImageActivity : ComponentActivity() {

    private var launcher:
            ActivityResultLauncher<TruvideoSdkImageEditParams>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContentView(R.layout.activity_image)
            val inputPath = intent.getStringExtra("inputPath")
            val outputPath = intent.getStringExtra("outputPath")
            lifecycleScope.launch {

                try {
                    /*launcher =
                        registerForActivityResult(TruvideoSdkImageEditContract()) { resultPath: String? ->
                            try {
                                val gson = Gson()
                                val jsonResult = gson.toJson(resultPath)
                                DotnetTruvideoImage.mainCallback?.onSuccess(jsonResult)

                            } catch (e: Exception) {
                                DotnetTruvideoImage.mainCallback?.onFailure("Result handling failed: ${e.message}")
                            }

                            finish()
                        }*/

                    launcher = registerForActivityResult(
                        TruvideoSdkImageEditContract()
                    ) { result: TruvideoSdkImageEditResult? ->

                        try {
                            val gson = Gson()
                            val jsonResult = gson.toJson(result)
                            DotnetTruvideoImage.mainCallback?.onSuccess(jsonResult)
                        } catch (e: Exception) {
                            DotnetTruvideoImage.mainCallback?.onFailure(
                                "Result handling failed: ${e.message}"
                            )
                        }

                        finish()
                    }

                    editImage(inputPath, outputPath, this@ImageActivity)

                } catch (e: Exception) {
                    DotnetTruvideoImage.mainCallback?.onFailure("Launcher error: ${e.message}")
                    finish()
                }
            }

        } catch (e: Exception) {
            DotnetTruvideoImage.mainCallback?.onFailure("Activity error: ${e.message}")
            finish()
        }
    }

    private fun editImage(
        path: String?,
        outputPath: String?,
        context: Context
    ) {
        try {
            if (path.isNullOrEmpty()) {
                throw Exception("Input path is null")
            }

            if (outputPath.isNullOrEmpty()) {
                throw Exception("Output path is null")
            }

            launcher?.launch(TruvideoSdkImageEditParams(inputPath = path, outputPath = outputPath))

        } catch (e: Exception) {
            DotnetTruvideoImage.mainCallback?.onFailure("Edit image failed: ${e.message}")
            finish()
        }
    }
}




/*
package com.truvideo.image

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.lifecycle.lifecycleScope
import com.google.gson.Gson
import com.truvideo.sdk.image.ui.edit.activities.edit.TruvideoSdkImageEditContract
import com.truvideo.sdk.image.ui.edit.activities.edit.TruvideoSdkImageEditParams
import kotlinx.coroutines.launch

class ImageActivity : ComponentActivity() {
    var launcher: ActivityResultLauncher<TruvideoSdkImageEditParams>? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_image)
        val inputPath: String? = intent.getStringExtra("inputPath")
        val outputPath: String? = intent.getStringExtra("inputPath")

        lifecycleScope.launch {
            launcher =
                registerForActivityResult(TruvideoSdkImageEditContract()) { resultPath: String? ->
                    // Handle result
                    val gson = Gson()
                    val jsonResult = gson.toJson(resultPath)
                    DotnetTruvideoImage.mainCallback?.onSuccess(jsonResult)
                    finish();
                }
            editImage(inputPath, outputPath, this@ImageActivity)
        }

    }

    //path: actual iamge path
    fun editImage(path: String?, outputPath: String?, context: Context) {
        //val outputPath = context.filesDir.path + "/result.png"
        // launch the activity for editing image by giving path
        launcher?.launch(
            TruvideoSdkImageEditParams(
                inputPath = path!!,
                outputPath = outputPath!!
            )
        )
    }

}
*/
