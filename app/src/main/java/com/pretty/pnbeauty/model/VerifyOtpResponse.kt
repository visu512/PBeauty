package com.pretty.pnbeauty.model

data class VerifyOtpRequest(
    val verificationId: String,
    val otp: String,
    val appId: String,
    val appSecret: String
)
