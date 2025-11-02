package com.comdeply.comment.entity

import jakarta.persistence.*
import java.time.LocalDateTime

/**
 * 사이트 엔티티
 *
 * 댓글 시스템을 사용하는 웹사이트를 나타내는 엔티티입니다.
 * 하나의 백엔드 서버에서 여러 사이트를 관리할 수 있도록 설계되었습니다.
 *
 * 주요 특징:
 * - 멀티 사이트 지원: 하나의 서버로 여러 사이트 관리
 * - 도메인 기반 접근 제어: allowedDomains로 허용된 도메인만 접근
 * - 커스터마이징: 테마, 색상, CSS 등 커스터마이징 옵션
 * - SSO 지원: Single Sign-On 기능 활성화 가능
 * - 모더레이션 설정: 댓글 모더레이션 기능 활성화/비활성화
 *
 * @property id 사이트 고유 ID
 * @property ownerId 사이트 소유자 ID
 * @property siteName 사이트 이름
 * @property domain 사이트 도메인
 * @property siteKey 사이트 키 (댓글 위젯에서 사용)
 * @property themeColor 테마 색상
 * @property customCss 커스텀 CSS
 * @property requireAuth 인증 필수 여부
 * @property enableModeration 모더레이션 활성화 여부
 * @property theme 테마 (light/dark)
 * @property language 언어 설정
 * @property allowedDomains 허용된 도메인 목록 (JSON 형식)
 * @property ssoEnabled SSO 활성화 여부
 * @property ssoSecretKey SSO 비밀키
 * @property ssoTokenExpirationMinutes SSO 토큰 만료 시간 (분)
 * @property ssoAllowedDomains SSO 허용 도메인 목록 (JSON 형식)
 */
@Entity
@Table(name = "sites")
data class Site(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val ownerId: Long,

    @Column(nullable = false)
    val siteName: String,

    @Column(nullable = false)
    val domain: String,

    @Column(nullable = false)
    val siteKey: String,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    val isActive: Boolean = true,

    // 설정 정보
    @Column(columnDefinition = "TEXT")
    val themeColor: String? = "#007bff",

    @Column(columnDefinition = "TEXT")
    val customCss: String? = null,

    @Column(nullable = false)
    val requireAuth: Boolean = false,

    @Column(nullable = false)
    val enableModeration: Boolean = true,

    @Column(nullable = false)
    val theme: String = "light",

    @Column(nullable = false)
    val language: String = "ko",

    // 허용 도메인 목록 (JSON 형태로 저장)
    @Column(columnDefinition = "TEXT")
    val allowedDomains: String? = null,

    // SSO 설정
    @Column(nullable = false)
    val ssoEnabled: Boolean = false,

    @Column(length = 500)
    val ssoSecretKey: String? = null,

    @Column
    val ssoTokenExpirationMinutes: Int? = 60,

    @Column(columnDefinition = "TEXT")
    val ssoAllowedDomains: String? = null
)
