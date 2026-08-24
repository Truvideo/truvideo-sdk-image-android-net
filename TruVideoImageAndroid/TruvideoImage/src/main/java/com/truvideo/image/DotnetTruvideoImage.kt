package com.truvideo.image

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.util.Log
import androidx.startup.AppInitializer
import com.google.gson.Gson
import com.truvideo.sdk.image.TruvideoSdkImage
//import com.truvideo.sdk.image.initializer.TruvideoSdkImageInitializer

import com.truvideo.sdk.image.interfaces.TruvideoSdkImageCallback
import com.truvideo.sdk.image.model.TruvideoSdkImageCropInformation
import com.truvideo.sdk.image.model.TruvideoSdkImageInformation
import com.truvideo.sdk.image.model.TruvideoSdkImageOutputFormat
import com.truvideo.sdk.image.model.TruvideoSdkImageRotation
import com.truvideo.sdk.model.exceptions.TruvideoSdkException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

import java.io.File
import kotlin.onSuccess


class DotnetTruvideoImage {
    companion object {
        var mainCallback: ImageCallback? = null

       /* @JvmStatic
        fun environment(callback: ImageCallback) {
            val environment = TruvideoSdkImage.environment
            callback.onSuccess("" + environment)
        }
        @JvmStatic
        fun version(callback: ImageCallback) {
            val version = TruvideoSdkImage.version
            callback.onSuccess("" + version)
        }
*/
        @JvmStatic
        fun getInfo(inputPath: String, callback: ImageCallback) {
            CoroutineScope(Dispatchers.Main).launch {
                val getInfo = TruvideoSdkImage.getInfo(inputPath)
                callback.onSuccess("" + getInfo)
            }
        }

        @JvmStatic
        fun getResultPath(context: Context, name: String, imageCallback: ImageCallback) {
            // get result path with dynamic name
            var outputPath = File("${context.filesDir}/${name}").path
            imageCallback.onSuccess(outputPath)
        }


        @JvmStatic
        fun getImageInfo(
            context: Context,
            imagePath: String,
            callback: ImageCallback
        ) {
            mainCallback = callback

            CoroutineScope(Dispatchers.Main).launch {
                TruvideoSdkImage.getInfo(
                    imagePath = imagePath,
                    callback = object :
                        TruvideoSdkImageCallback<TruvideoSdkImageInformation> {

                        override fun onComplete(result: TruvideoSdkImageInformation) {
                            val gson = Gson()
                            val jsonResult = gson.toJson(result)
                            callback.onSuccess(jsonResult)
                        }

                        override fun onError(exception: TruvideoSdkException) {
                            callback.onFailure(exception.toString())
                        }
                    }
                )
            }
        }


        @JvmStatic
        fun editImage(
            context: Context,
            inputPath: String,
            outputPath: String,
            imageCallback: ImageCallback
        ) {
            CoroutineScope(Dispatchers.Main).launch {
               /* AppInitializer.getInstance(context.applicationContext)
                    .initializeComponent(TruvideoSdkImageInitializer::class.java)*/
                mainCallback = imageCallback
                val intent = Intent(context.applicationContext, ImageActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK
                }
                context.applicationContext.startActivity(
                    intent.putExtra("inputPath", inputPath).putExtra("outputPath", outputPath)
                )
            }
        }

        @JvmStatic
        fun edit(
            context: Context,
            imagePath: String,
            resultPath: String,
            rotationValue: ImageRotation?,
            cropInformation: TruVideoSdkImageCropInformation?,
            horizontalFlip: Boolean,
            verticalFlip: Boolean,
            width: Int,
            height: Int,
            outputFormatValue: ImageOutputFormat?,
            compressionQuality: Int, callback: ImageCallback
        ) {
            mainCallback = callback

            val rotationType = ImageRotationConverter.imageRotationType(rotationValue)
            val outputFormatValueType = ImageOutPutFormatConverter.imageOutPutFormatType(outputFormatValue)
            val rotation =
                if (rotationType == TruVideoSdkImageRotation.ROTATE_0) {
                    TruvideoSdkImageRotation.ROTATE_0
                } else if (rotationType == TruVideoSdkImageRotation.ROTATE_90) {
                    TruvideoSdkImageRotation.ROTATE_90
                } else if (rotationType == TruVideoSdkImageRotation.ROTATE_180) {
                    TruvideoSdkImageRotation.ROTATE_180
                } else if (rotationType == TruVideoSdkImageRotation.ROTATE_270) {
                    TruvideoSdkImageRotation.ROTATE_270
                } else {
                    null
                }
            val outputFormat =
                if (outputFormatValueType == TruVideoSdkImageOutputFormat.JPG) {
                    TruvideoSdkImageOutputFormat.PNG
                } else {
                    TruvideoSdkImageOutputFormat.JPG
                }

            val crop = TruvideoSdkImageCropInformation(cropInformation!!.left,cropInformation.top,cropInformation.width,cropInformation.height)

            CoroutineScope(Dispatchers.Main).launch {
                TruvideoSdkImage.edit(
                    imagePath = imagePath,
                    resultPath = resultPath,
                    rotation = rotation,
                    cropInformation = crop,
                    horizontalFlip = horizontalFlip,
                    verticalFlip = verticalFlip,
                    width = width,
                    height = height,
                    outputFormat = outputFormat,
                    compressionQuality = compressionQuality,
                    callback = object : TruvideoSdkImageCallback<String> {
                        override fun onComplete(result: String) {
                            callback.onSuccess("" + result)
                        }

                        override fun onError(exception: TruvideoSdkException) {
                            callback.onSuccess("" + exception.toString())
                        }

                    }
                )

            }
        }

        @JvmStatic
        fun editBitmap(
            context: Context,
            bitmap: Bitmap,
            rotationValue:ImageRotation?,
            cropInformation: TruVideoSdkImageCropInformation?,
            horizontalFlip: Boolean,
            verticalFlip: Boolean,
            width: Int,
            height: Int,
            callback: ImageCallback
        ) {
            val rotationType = ImageRotationConverter.imageRotationType(rotationValue)

            val rotation =
                if (rotationType == TruVideoSdkImageRotation.ROTATE_0) {
                    TruvideoSdkImageRotation.ROTATE_0
                } else if (rotationType == TruVideoSdkImageRotation.ROTATE_90) {
                    TruvideoSdkImageRotation.ROTATE_90
                } else if (rotationType == TruVideoSdkImageRotation.ROTATE_180) {
                    TruvideoSdkImageRotation.ROTATE_180
                } else if (rotationType == TruVideoSdkImageRotation.ROTATE_270) {
                    TruvideoSdkImageRotation.ROTATE_270
                } else {
                    null
                }
            val crop = TruvideoSdkImageCropInformation(cropInformation!!.left,cropInformation.top,cropInformation.width,cropInformation.height)

            CoroutineScope(Dispatchers.Main).launch {
                TruvideoSdkImage.editBitmap(
                    bitmap = bitmap,
                    rotation = rotation,
                    cropInformation = crop,
                    horizontalFlip = horizontalFlip,
                    verticalFlip = verticalFlip,
                    width = width,
                    height = height,
                    callback = object : TruvideoSdkImageCallback<Bitmap> {
                        override fun onComplete(result: Bitmap) {
                            callback.onSuccess("" + result)
                        }

                        override fun onError(exception: TruvideoSdkException) {
                            callback.onSuccess("" + exception.toString())
                        }
                    })

            }
        }


    }



}