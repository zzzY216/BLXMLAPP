package com.software.detail.ui.detail.adapter

import androidx.lifecycle.ViewModel
import com.software.common.domain.model.BiliDataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class BiliDetailViewModel @Inject constructor(

) : ViewModel() {
    private val _uiState = MutableStateFlow(BiliDataState())
    val uiState = _uiState.asStateFlow()
}