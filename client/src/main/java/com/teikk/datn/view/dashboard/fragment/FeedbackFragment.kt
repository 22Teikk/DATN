package com.teikk.datn.view.dashboard.fragment

import android.widget.LinearLayout
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.teikk.datn.R
import com.teikk.datn.base.BaseFragment
import com.teikk.datn.base.GridSpacingItemDecoration
import com.teikk.datn.data.model.advanced.FeedbackUser
import com.teikk.datn.databinding.FragmentFeedbackBinding
import com.teikk.datn.databinding.FragmentLoginBinding
import com.teikk.datn.view.dashboard.DashBoardViewModel
import com.teikk.datn.view.dashboard.adapter.FeedbackAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FeedbackFragment : BaseFragment<FragmentFeedbackBinding>() {
    private val viewModel by activityViewModels<DashBoardViewModel>()
    private val feedbackAdapter by lazy {
        FeedbackAdapter()
    }
    override fun getLayoutResId(): Int {
        return R.layout.fragment_feedback
    }

    override fun init() {
        with(binding) {
            rcvFeedback.apply {
                setHasFixedSize(true)
                layoutManager = androidx.recyclerview.widget.LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
                adapter = feedbackAdapter
            }
        }
    }

    override fun initEvent() {
        with(binding) {
            btnBack.setOnClickListener {
                findNavController().navigateUp()
            }
        }
    }

    override fun initObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            combine(viewModel.userFeedback, viewModel.feedbacks) { users, feedback ->
                feedback.map { feedback ->
                    val user = users.find { it.id == feedback.userId }
                    FeedbackUser(
                        feedback,
                        user
                    )
                } // Kết quả của map sẽ là List<FeedbackUser>
            }.collectLatest {
                feedbackAdapter.submitList(it) // it bây giờ là List<FeedbackUser>
            }
        }
    }

    override val onBackPressedCallback: OnBackPressedCallback
        get() = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                findNavController().navigateUp()
            }
        }
}