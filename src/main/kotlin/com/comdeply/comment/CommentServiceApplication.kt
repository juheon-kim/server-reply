package com.comdeply.comment

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

/**
 * Reply Backend - 댓글 시스템 백엔드 애플리케이션
 *
 * 멀티 사이트 댓글 시스템의 메인 애플리케이션 클래스입니다.
 * Spring Boot 애플리케이션을 시작하며, 댓글 관리, 사용자 인증, 결제 연동 등의 기능을 제공합니다.
 *
 * 주요 기능:
 * - 댓글 CRUD 및 계층형 댓글 구조 지원
 * - JWT 및 OAuth2 기반 사용자 인증
 * - 포트원 결제 시스템 연동
 * - Cloudflare R2 파일 저장소 연동
 * - WebSocket 기반 실시간 댓글 업데이트
 * - 관리자 대시보드 및 통계
 *
 * @author Comdeply Team
 * @since 2024
 */
@SpringBootApplication(scanBasePackages = ["com.comdeply.comment"])
class CommentServiceApplication

/**
 * 애플리케이션 진입점
 *
 * @param args 명령줄 인수
 */
fun main(args: Array<String>) {
    runApplication<CommentServiceApplication>(*args)
}
