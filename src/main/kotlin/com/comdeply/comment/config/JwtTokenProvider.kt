package com.comdeply.comment.config

import io.jsonwebtoken.ExpiredJwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.MalformedJwtException
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.UnsupportedJwtException
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.Authentication
import org.springframework.stereotype.Component
import java.security.Key
import java.util.Date

/**
 * JWT 토큰 생성 및 검증을 담당하는 컴포넌트
 *
 * JWT (JSON Web Token)를 사용하여 사용자 인증을 처리합니다.
 * 사용자 ID 또는 관리자 ID를 기반으로 토큰을 생성하고, 토큰의 유효성을 검증합니다.
 *
 * 주요 기능:
 * - 사용자/관리자 토큰 생성
 * - 토큰 유효성 검증
 * - 토큰에서 사용자 ID 추출
 *
 * @property jwtSecret JWT 서명에 사용되는 비밀키 (application.yml에서 주입)
 * @property jwtExpiration 토큰 만료 시간 (밀리초 단위, 기본값: 24시간)
 */
@Component
class JwtTokenProvider {
    @Value("\${jwt.secret}")
    private lateinit var jwtSecret: String

    @Value("\${jwt.expiration}")
    private val jwtExpiration: Long = 86400000 // 24시간

    private val key: Key by lazy { Keys.hmacShaKeyFor(jwtSecret.toByteArray()) }

    /**
     * Spring Security Authentication 객체로부터 JWT 토큰을 생성합니다.
     *
     * @param authentication Spring Security 인증 객체
     * @return 생성된 JWT 토큰 문자열
     */
    fun generateToken(authentication: Authentication): String {
        val userPrincipal = authentication.principal as UserPrincipal
        val expiryDate = Date(Date().time + jwtExpiration)

        return Jwts
            .builder()
            .setSubject(userPrincipal.id.toString())
            .setIssuedAt(Date())
            .setExpiration(expiryDate)
            .signWith(key, SignatureAlgorithm.HS512)
            .compact()
    }

    /**
     * 관리자 ID로부터 JWT 토큰을 생성합니다.
     *
     * @param adminId 관리자 ID
     * @return 생성된 JWT 토큰 문자열 (type: "admin" 클레임 포함)
     */
    fun generateTokenFromAdminId(adminId: Long): String {
        val expiryDate = Date(Date().time + jwtExpiration)

        return Jwts
            .builder()
            .setSubject(adminId.toString())
            .claim("type", "admin")
            .setIssuedAt(Date())
            .setExpiration(expiryDate)
            .signWith(key, SignatureAlgorithm.HS512)
            .compact()
    }

    /**
     * JWT 토큰에서 관리자 ID를 추출합니다.
     *
     * @param token JWT 토큰 문자열
     * @return 관리자 ID
     * @throws Exception 토큰이 유효하지 않거나 파싱 실패 시
     */
    fun getAdminIdFromToken(token: String): Long {
        val claims =
            Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .body

        return claims.subject.toLong()
    }

    /**
     * 사용자 ID로부터 JWT 토큰을 생성합니다.
     *
     * @param userId 사용자 ID
     * @return 생성된 JWT 토큰 문자열
     */
    fun generateTokenFromUserId(userId: Long): String {
        val expiryDate = Date(Date().time + jwtExpiration)

        return Jwts
            .builder()
            .setSubject(userId.toString())
            .setIssuedAt(Date())
            .setExpiration(expiryDate)
            .signWith(key, SignatureAlgorithm.HS512)
            .compact()
    }

    /**
     * 관리자용 JWT 토큰을 생성합니다 (generateTokenFromAdminId와 동일한 기능).
     *
     * @param adminId 관리자 ID
     * @return 생성된 JWT 토큰 문자열 (type: "admin" 클레임 포함)
     */
    fun generateAdminToken(adminId: Long): String {
        val expiryDate = Date(Date().time + jwtExpiration)

        return Jwts
            .builder()
            .setSubject(adminId.toString())
            .claim("type", "admin")
            .setIssuedAt(Date())
            .setExpiration(expiryDate)
            .signWith(key, SignatureAlgorithm.HS512)
            .compact()
    }

    /**
     * JWT 토큰에서 사용자 ID를 추출합니다.
     *
     * @param token JWT 토큰 문자열
     * @return 사용자 ID
     * @throws Exception 토큰이 유효하지 않거나 파싱 실패 시
     */
    fun getUserIdFromToken(token: String): Long {
        val claims =
            Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .body

        return claims.subject.toLong()
    }

    /**
     * JWT 토큰의 유효성을 검증합니다.
     *
     * 토큰의 서명, 만료 시간, 형식을 확인하여 유효한 토큰인지 검증합니다.
     *
     * @param token 검증할 JWT 토큰 문자열
     * @return 토큰이 유효하면 true, 그렇지 않으면 false
     */
    fun validateToken(token: String): Boolean {
        try {
            Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
            return true
        } catch (ex: MalformedJwtException) {
            println("Invalid JWT token")
        } catch (ex: ExpiredJwtException) {
            println("Expired JWT token")
        } catch (ex: UnsupportedJwtException) {
            println("Unsupported JWT token")
        } catch (ex: IllegalArgumentException) {
            println("JWT claims string is empty")
        }
        return false
    }

    /**
     * 토큰 만료 시간을 초 단위로 반환합니다.
     *
     * @return 토큰 만료 시간 (초 단위)
     */
    fun getTokenExpirationTime(): Long {
        return jwtExpiration / 1000 // 초 단위로 반환
    }
}
