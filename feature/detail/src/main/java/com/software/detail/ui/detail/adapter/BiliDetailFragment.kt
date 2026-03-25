package com.software.detail.ui.detail.adapter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.software.detail.databinding.FragmentBiliDetailBinding

class BiliDetailFragment : Fragment() {
    private var _binding : FragmentBiliDetailBinding ?= null
    private val binding get() = _binding!!
    private val viewModel: BiliDetailViewModel by viewModels()
    private val replyAdapter = ReplyAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBiliDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.playerView.player = viewModel.player
        binding.reReply.layoutManager = LinearLayoutManager(context)
        binding.reReply.adapter = replyAdapter
        viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.uiState.collect { state ->
                binding.tvTitle.text = state.videoDetail?.title
                binding.btnLike
            }
        }
    }
}