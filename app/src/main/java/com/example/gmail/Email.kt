package com.example.gmail

data class Email(
    val sender: String,
    val subject: String,
    val content: String,
    val timestamp: String,
    var isStarred: Boolean = false,
    val avatarColor: Int // Dùng màu để mô phỏng avatar chữ cái
) {
    // Hàm tiện ích để tạo dữ liệu mẫu
    companion object {
        fun getSampleEmails() = mutableListOf(
            Email("Edurila.com", "$19 Only (First 10 spots) - Bestselling...", "Are you looking to Learn Web Designin...", "12:34 PM", false, android.R.color.holo_blue_light),
            Email("Chris Abad", "Help make Campaign Monitor better", "Let us know your thoughts! No Images...", "11:22 AM", true, android.R.color.holo_orange_light),
            Email("Tuto.com", "8h de formation gratuite et les nouveau...", "Photoshop, SEO, Blender, CSS, WordPre...", "11:04 AM", false, android.R.color.holo_green_light),
            Email("support", "Société OVH : suivi de vos services - hp...", "SAS OVH - http://www.ovh.com 2 rue K...", "10:26 AM", true, android.R.color.darker_gray),
            Email("Matt from Ionic", "The New Ionic Creator Is Here!", "Announcing the all-new Creator, build...", "10:07 AM", false, android.R.color.holo_green_dark)
        )
    }
}