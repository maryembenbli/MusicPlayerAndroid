package com.example.localmusicplayer

class MusicRepository(private val dao: TrackDao) {

    fun observeLibrary() = dao.observeAll()

    suspend fun ensureLocalDefaults() {
        if (dao.count() > 0) return

        val defaults = listOf(
            TrackEntity("local_adele", "Easy On Me - Adele", "LOCAL", resId = R.raw.adele_easyonme),
            TrackEntity("local_katy", "Teenage Dream - Katy Perry", "LOCAL", resId = R.raw.katyperry_teenagedream),
            TrackEntity("local_snap", "Snap - Rosa Linn", "LOCAL", resId = R.raw.rosalinn_snap),
            TrackEntity("local_snowman", "Snowman - Sia", "LOCAL", resId = R.raw.sia_snowman),
            TrackEntity("local_kinkhamam", "Kaso - Kinkhamam fik", "LOCAL", resId = R.raw.kinkhamam),
            TrackEntity("local_haifa", "Badna Nroue - Haifa Wehbe", "LOCAL", resId = R.raw.haifawehbe_badnanroue),
            TrackEntity("local_loumni", "Kaso - Loumni", "LOCAL", resId = R.raw.loumni),
            TrackEntity("local_hips", "Shakira - Hips Don't Lie", "LOCAL", resId = R.raw.hipsdontlie),
        )

        defaults.forEach { dao.upsert(it) }
    }

    suspend fun searchOnline(q: String): List<DzTrack> =
        ApiClient.deezer.search(q).data

    suspend fun addOnline(dz: DzTrack) {
        val id = "api_${dz.id}"
        dao.upsert(
            TrackEntity(
                id = id,
                title = dz.title ?: "Unknown",
                source = "URL",
                url = dz.preview
            )
        )
    }
}