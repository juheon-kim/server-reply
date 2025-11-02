package com.comdeply.comment.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

/**
 * 댓글 엔티티
 *
 * 사이트의 페이지에 작성된 댓글을 나타내는 엔티티입니다.
 * 계층형 구조를 지원하여 대댓글(답글)을 표현할 수 있습니다.
 *
 * 주요 특징:
 * - 계층형 구조: parentId와 depth를 통해 대댓글 지원
 * - 소수점 기반 정렬: sortOrder를 사용하여 유연한 정렬 지원
 * - 상태 관리: PENDING, APPROVED, REJECTED 상태 관리
 * - 좋아요/싫어요: likeCount, dislikeCount로 추천 시스템 지원
 * - IP 주소 저장: 댓글 작성자의 IP 주소 저장 (IPv6 지원)
 *
 * @property id 댓글 고유 ID
 * @property siteId 사이트 ID
 * @property siteKey 사이트 키 (검색 성능 향상을 위한 비정규화 필드)
 * @property pageId 페이지 식별자 (고객 사이트의 페이지 URL 등)
 * @property userId 작성자 ID
 * @property parentId 부모 댓글 ID (대댓글인 경우)
 * @property depth 댓글 깊이 (1: 최상위, 2: 답글, 3: 답글의 답글)
 * @property sortOrder 정렬 순서 (소수점 기반, 예: 1.0, 1.1, 1.11)
 * @property content 댓글 내용
 * @property status 댓글 상태 (PENDING, APPROVED, REJECTED)
 * @property isDeleted 삭제 여부 (soft delete)
 * @property isModerated 모더레이션 완료 여부
 * @property likeCount 좋아요 수
 * @property dislikeCount 싫어요 수
 * @property userNickname 작성자 닉네임 (비정규화 - 성능 향상)
 * @property userProfileImageUrl 작성자 프로필 이미지 URL
 * @property ipAddress 작성자 IP 주소
 * @property attachments 첨부파일 목록
 */
@Entity
@Table(name = "comments")
data class Comment(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val siteId: Long,

    @Column(nullable = true)
    val siteKey: String? = null,

    @Column(nullable = false)
    val pageId: String, // 고객 사이트의 페이지 식별자

    @Column(nullable = false)
    val userId: Long,

    @Column(nullable = true)
    val parentId: Long? = null, // 대댓글을 위한 부모 댓글 ID

    @Column(nullable = false)
    val depth: Int = 1, // 댓글 깊이 (1: 최상위 댓글, 2: 답글, 3: 답글의 답글...)

    @Column(nullable = false, precision = 10, scale = 3)
    val sortOrder: BigDecimal = BigDecimal.ZERO, // 정렬 순서 (소수점 기반 - 1.0, 1.1, 1.11...)

    @Column(columnDefinition = "TEXT", nullable = false)
    val content: String,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    val isDeleted: Boolean = false,

    @Column(nullable = false)
    val isModerated: Boolean = false,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: CommentStatus = CommentStatus.PENDING,

    @Column(nullable = false)
    val likeCount: Int = 0,

    @Column(nullable = false)
    val dislikeCount: Int = 0,

    // 사용자 정보 (비정규화 - 성능을 위해)
    @Column(nullable = false)
    val userNickname: String,

    @Column(nullable = true)
    val userProfileImageUrl: String? = null,

    // IP 주소 정보
    @Column(nullable = true, length = 45) // IPv6 지원을 위해 45자
    val ipAddress: String? = null,

    // 첨부파일 관계
    @OneToMany(mappedBy = "comment", cascade = [CascadeType.ALL], orphanRemoval = true)
    val attachments: MutableList<CommentAttachment> = mutableListOf()
)
