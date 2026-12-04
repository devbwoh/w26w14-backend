package kr.ac.kumoh.s20260000.w26w14_backend.domain.song.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.dto.CreateSongRequest
import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.dto.SongResponse
import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.dto.UpdateSongRequest
import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.service.SongService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.*
import java.util.*

@Tag(name = "Songs", description = "노래 관리 API")
@RestController
@RequestMapping("/api/v1/songs")
class SongController(
    private val songService: SongService
) {
    @Operation(summary = "노래 등록")
    @PostMapping
    fun createSong(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreateSongRequest
    ): ResponseEntity<SongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED).body(songService.createSong(userId, request))
    }

    @Operation(summary = "노래 조회")
    @GetMapping("/{id}")
    fun getSong(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<SongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(songService.getSong(userId, id))
    }

    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllSongs(
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<List<SongResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(songService.getAllSongs(userId))
    }

    @Operation(summary = "노래 수정")
    @PutMapping("/{id}")
    fun updateSong(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateSongRequest
    ): ResponseEntity<SongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(songService.updateSong(userId, id, request))
    }

    @Operation(summary = "노래 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteSong(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ) {
        val userId = UUID.fromString(jwt.subject)
        songService.deleteSong(userId, id)
    }
}
