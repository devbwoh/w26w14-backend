package kr.ac.kumoh.s20260000.w26w14_backend.domain.song.repository

import kr.ac.kumoh.s20260000.w26w14_backend.domain.song.entity.Song
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

interface SpringDataSongRepository : JpaRepository<Song, UUID> {
    fun findByIdAndUserId(id: UUID, userId: UUID): Song?
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<Song>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

@Repository
class JpaSongRepository(
    private val jpaRepository: SpringDataSongRepository
) : SongRepository {

    override fun save(song: Song): Song =
        jpaRepository.save(song)

    override fun findByIdAndUserId(id: UUID, userId: UUID): Song? =
        jpaRepository.findByIdAndUserId(id, userId)

    override fun findAllByUserId(userId: UUID): List<Song> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)

    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean =
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}
