package com.teikk.datn.data.model.advanced

import com.teikk.datn.data.model.Feedback
import com.teikk.datn.data.model.UserProfile

data class FeedbackUser(
    var feedback: Feedback,
    var user: UserProfile?
)
