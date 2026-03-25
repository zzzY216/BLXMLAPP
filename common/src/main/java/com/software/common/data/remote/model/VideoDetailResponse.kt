package com.software.common.data.remote.model

@Serializable
data class VideoDetailResponse(
    val bvid: String,
    val owner: VideoOwnerResponse,
    val stat: VideoStatResponse
)

@Serializable
data class VideoStatResponse(
    val view: Int,
    val like: Int,
    val coin: Int,
    val favorite: Int,
    val share: Int,
    val danmaku: Int,
    val reply: Int
)

@Serializable
data class VideoOwnerResponse(
    val mid: Long,
    val name: String,
    val face: String
)

// --- Mapper 转换函数 ---
// 这些函数依然保留，它们负责把网络数据“洗”成业务数据

fun VideoDetailResponse.toDomain(): VideoDetailDomain {
    return VideoDetailDomain(
        bvid = bvid,
        owner = owner.toDomain(),
        stat = stat.toDomain()
    )
}

fun VideoStatResponse.toDomain(): VideoStatDomain {
    return VideoStatDomain(
        view = view,
        like = like,
        coin = coin,
        favorite = favorite,
        share = share,
        danmaku = danmaku,
        reply = reply
    )
}

fun VideoOwnerResponse.toDomain(): VideoOwnerDomain {
    return VideoOwnerResponse(
        mid = mid,
        name = name,
        face = face
    )
}