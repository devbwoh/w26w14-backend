package kr.ac.kumoh.s20260000.w26w14_backend.domain.song.service

import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.dto.CreateSongRequest
import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.dto.SongResponse
import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.dto.UpdateSongRequest
import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.repository.SongRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)
class SongService(
    private val songRepository: SongRepository
) {
    @Transactional
    fun createSong(userId: UUID, request: CreateSongRequest): SongResponse {
        val saved = songRepository.save(request.toEntity(userId))
        return SongResponse.from(saved)
    }

    fun getSong(userId: UUID, id: UUID): SongResponse {
        val song = songRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 곡을 찾을 수 없습니다: $id")
        return SongResponse.from(song)
    }

    fun getAllSongs(userId: UUID): List<SongResponse> =
        songRepository.findAllByUserId(userId).map(SongResponse::from)

    @Transactional
    fun updateSong(userId: UUID, id: UUID, request: UpdateSongRequest): SongResponse {
        val existing = songRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 곡을 찾을 수 없습니다: $id")

        existing.title = request.title
        existing.artist = request.artist
        existing.rating = request.rating
        existing.lyrics = request.lyrics

        return SongResponse.from(songRepository.save(existing))
    }

    @Transactional
    fun deleteSong(userId: UUID, id: UUID) {
        if (!songRepository.deleteByIdAndUserId(id, userId)) {
            throw NoSuchElementException("삭제할 곡을 찾을 수 없습니다: $id")
        }
    }
}
