package com.pretty.pnbeauty.model



data class OtpResponse(
    val success: Boolean,
    val verificationId: String?,
    val message: String?
)