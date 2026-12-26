package com.aurora.music.core.catalog

import com.aurora.music.core.model.Song

/** Catalog lookup is intentionally separate from playback. */
interface MusicCatalogRepository {
    suspend fun searchSongs(query: String, pageToken: String? = null): CatalogPage<Song>
}

data class CatalogPage<T>(
    val items: List<T>,
    val nextPageToken: String? = null,
)
