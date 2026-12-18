package org.kirya343.playlist.internal.datasource.repository;

import java.util.List;
import java.util.Optional;

import org.kirya343.playlist.api.enums.PlaylistType;
import org.kirya343.playlist.internal.datasource.model.PlaylistModel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface PlaylistRepository extends 
        JpaRepository<PlaylistModel, Long>,
        JpaSpecificationExecutor<PlaylistModel> {

    @Query("SELECT p FROM PlaylistModel p WHERE p.id = :playlistId")
    @EntityGraph(attributePaths = { "queue" })
    Optional<PlaylistModel> findById(
        @Param("playlistId") Long playlistId
    );

    @Query("SELECT p FROM PlaylistModel p WHERE p.id IN :playlistIds")
    @EntityGraph(attributePaths = { "queue", "savedBy" })
    List<PlaylistModel> findAllById(
        @Param("playlistIds") List<Long> playlistIds
    );

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        DELETE FROM QueueItemModel qi
        WHERE qi.playlist.id = :playlistId
        """)
    int deleteAllByPlaylistId(
        @Param("playlistId") Long playlistId
    );

    @Query("""
        SELECT p
        FROM PlaylistModel p
        WHERE p.ownerId = :userId 
        AND p.type = :type
        """)
    Optional<PlaylistModel> findPlaylistByTypeByOwnerId(
        @Param("userId") Long userId,
        @Param("type") PlaylistType type
    );

    @Query("""
        SELECT p.id
        FROM PlaylistModel p
        WHERE (
            p.ownerId = :userId
            OR EXISTS (
                SELECT sp
                FROM SavedPlaylistModel sp
                WHERE sp.playlist = p
                AND sp.userId = :userId
            )
        )
        AND p.type IN :types
    """)
    @EntityGraph(attributePaths = { "queue" })
    List<Long> findUserPlaylistsByTypes(
        @Param("userId") Long userId, 
        @Param("types") List<PlaylistType> types
    );

    @Modifying
    @Transactional 
    @Query(value = """
        INSERT INTO playlist (owner_id, type, name)
        SELECT :userId, 'LIKED', 'Liked Songs'
        WHERE NOT EXISTS (
            SELECT 1
            FROM playlist
            WHERE owner_id = :userId
            AND type = 'LIKED'
        )
        """, nativeQuery = true)
    int getOrCreateLikedPlaylistIfNotExists(@Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query(value = """
        INSERT IGNORE INTO queue_items (playlist_id, audio_id, position)
        SELECT :targetPlaylistId, qi.audio_id, qi.position
        FROM queue_items qi
        WHERE qi.playlist_id = :sourcePlaylistId
        """, nativeQuery = true)
    int copyPlaylistItems(
        @Param("sourcePlaylistId") Long sourcePlaylistId,
        @Param("targetPlaylistId") Long targetPlaylistId
    );
}
