package com.truvideo.image

object ImageOutPutFormatConverter {
    @JvmStatic
    fun imageOutPutFormatType(mode: ImageOutputFormat?): TruVideoSdkImageOutputFormat {
        return when (mode) {
            ImageOutputFormat.PNG -> TruVideoSdkImageOutputFormat.PNG
            ImageOutputFormat.JPG -> TruVideoSdkImageOutputFormat.JPG
            else -> TruVideoSdkImageOutputFormat.PNG // default case
        }
    }
}