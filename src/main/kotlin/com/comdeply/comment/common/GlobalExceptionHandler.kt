package com.comdeply.comment.common

import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

/**
 * 전역 예외 처리 핸들러
 *
 * 애플리케이션 전역에서 발생하는 예외를 일관된 형식으로 처리합니다.
 * 모든 예외를 ErrorResponse 형식으로 변환하여 클라이언트에 반환합니다.
 *
 * 처리하는 예외 유형:
 * - 일반 예외 (Exception): 500 Internal Server Error
 * - 검증 예외 (MethodArgumentNotValidException): 200 OK (에러 메시지 포함)
 * - 비즈니스 예외 (BusinessException): 비즈니스 예외에 정의된 HTTP 상태 코드
 * - 잘못된 인수 예외 (IllegalArgumentException): 400 Bad Request
 */
@RestControllerAdvice
class GlobalExceptionHandler {
    private val log = LoggerFactory.getLogger(this::class.java)

    @ExceptionHandler(Exception::class)
    fun handleException(e: Exception): ResponseEntity<ErrorResponse<Nothing>> {
        log.error("Unhandled exception occurred", e)
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(
                ErrorResponse(
                    success = false,
                    message = "서버 내부 오류가 발생했습니다.",
                    data = null,
                    error = e.message ?: "서버 내부 오류가 발생했습니다."
                )
            )
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(e: MethodArgumentNotValidException): ResponseEntity<ErrorResponse<Nothing>> {
//        val errorMessage =
//            e.bindingResult.fieldErrors
//                .joinToString(", ") { "${it.field}: ${it.defaultMessage}" }
        val errorMessage =
            e
                .bindingResult
                .fieldErrors
                .joinToString(", ") { "${it.defaultMessage}" }

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(
                ErrorResponse(
                    success = false,
                    message = errorMessage,
                    data = null,
                    error = errorMessage
                )
            )
    }

    @ExceptionHandler(BusinessException::class)
    fun handleBusinessException(e: BusinessException): ResponseEntity<ErrorResponse<Nothing>> =
        ResponseEntity
            .status(e.status)
            .body(
                ErrorResponse(
                    success = false,
                    message = e.message,
                    data = null,
                    error = e.message
                )
            )

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgumentException(e: IllegalArgumentException): ResponseEntity<ErrorResponse<Nothing>> =
        ResponseEntity
            .status(e.message?.let { HttpStatus.BAD_REQUEST } ?: HttpStatus.INTERNAL_SERVER_ERROR)
            .body(
                ErrorResponse(
                    success = false,
                    message = e.message,
                    data = null,
                    error = e.message
                )
            )
}
