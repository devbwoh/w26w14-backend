package kr.ac.kumoh.s20260000.w26w14_backend.domain.song.repository

import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.entity.Song
import java.util.*

interface SongRepository {
    fun save(song: Song): Song
    fun findByIdAndUserId(id: UUID, userId: UUID): Song?
    fun findAllByUserId(userId: UUID): List<Song>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}
