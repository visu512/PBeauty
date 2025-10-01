package com.pretty.pnbeauty.screen

import com.pretty.pnbeauty.OtpRequest
import com.pretty.pnbeauty.OtpResponse
import com.pretty.pnbeauty.VerifyOtpRequest
import com.pretty.pnbeauty.VerifyOtpResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface OtplessApiService {
    @POST("otp/send")
    suspend fun sendOtp(@Body request: OtpRequest): Response<OtpResponse>

    @POST("otp/verify")
    suspend fun verifyOtp(@Body request: VerifyOtpRequest): Response<VerifyOtpResponse>
}