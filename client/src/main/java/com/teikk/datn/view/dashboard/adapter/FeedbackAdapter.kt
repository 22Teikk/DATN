package com.teikk.datn.view.dashboard.adapter

import androidx.recyclerview.widget.DiffUtil
import com.bumptech.glide.Glide
import com.teikk.datn.R
import com.teikk.datn.base.BaseListAdapter
import com.teikk.datn.data.model.advanced.FeedbackUser
import com.teikk.datn.databinding.ItemFeedbackBinding

class FeedbackAdapter : BaseListAdapter<FeedbackUser, ItemFeedbackBinding>(DIFF_CALLBACK) {
    companion object {
        val DIFF_CALLBACK = object: DiffUtil.ItemCallback<FeedbackUser>() {
            override fun areItemsTheSame(oldItem: FeedbackUser, newItem: FeedbackUser): Boolean {
                return oldItem == newItem
            }

            override fun areContentsTheSame(oldItem: FeedbackUser, newItem: FeedbackUser): Boolean {
                return oldItem == newItem
            }

        }
    }
    override fun getLayout(viewType: Int): Int {
        return R.layout.item_feedback
    }

    override fun onBindViewHolder(
        holder: BaseListAdapter.Companion.BaseViewHolder<ItemFeedbackBinding>,
        position: Int
    ) {
        with(holder.binding) {
            val feedback = getItem(position).feedback
            val user = getItem(position).user
            txtTime.text = feedback.createdAt
            txtTitle.text = feedback.title
            Glide.with(root).load(user?.imageUrl).into(imgAvatar)
            txtName.text = user?.name
            txtRate.text = feedback.star.toString()
        }
    }
}