package com.software.common.domain.model

data class BiliDataState (
    val state: State = State.Idle,
    val videoDetail: VideoDetialDomain ?= null,
)

sealed class State {
    object Idle: State()
    object Loading: State()
    object Success: State()
    object Error(val message: String): State()
}