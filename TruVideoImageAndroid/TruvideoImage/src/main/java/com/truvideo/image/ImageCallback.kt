package com.truvideo.image

interface ImageCallback {
    fun onSuccess(result: String?)
    fun onFailure(error: String?)
}