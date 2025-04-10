package com.truvideo.image

object ImageRotationConverter {

    @JvmStatic
    fun imageRotationType(mode: ImageRotation?): TruVideoSdkImageRotation {
        return when (mode) {
            ImageRotation.ROTATE_0 -> TruVideoSdkImageRotation.ROTATE_0
            ImageRotation.ROTATE_90 -> TruVideoSdkImageRotation.ROTATE_90
            ImageRotation.ROTATE_180 -> TruVideoSdkImageRotation.ROTATE_180
            ImageRotation.ROTATE_270 -> TruVideoSdkImageRotation.ROTATE_270
            else -> TruVideoSdkImageRotation.ROTATE_0 // default case
        }
    }
}