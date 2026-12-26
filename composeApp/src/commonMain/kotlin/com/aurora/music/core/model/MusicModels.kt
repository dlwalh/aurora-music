package com.aurora.music.core.model

@JvmInline
value class SongId(val value: String)

@JvmInline
value class ArtistId(val value: String)

data class Artist(
    val id: ArtistId,
    val name: String,
    val artworkUrl: String? = null,
)

data class Song(
    val id: SongId,
    val title: String,
    val artists: List<Artist>,
    val albumTitle: String? = null,
    val artworkUrl: String? = null,
    val durationMs: Long? = null,
    val source: MusicSource = MusicSource.YOUTUBE,
)

enum class MusicSource { YOUTUBE, LOCAL }
