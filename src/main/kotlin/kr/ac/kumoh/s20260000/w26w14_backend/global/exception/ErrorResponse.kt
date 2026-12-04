package kr.ac.kumoh.s20260000.w26w14_backend.global.exception

import java.time.OffsetDateTime

data class ErrorResponse(
    val timestamp: OffsetDateTime = OffsetDateTime.now(),
    val status: Int,
    val error: String,
    val message: String
)
