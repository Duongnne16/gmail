package com.example.gmail

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemEmailBinding

class EmailAdapter(private val emails: MutableList<Email>) :
    RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    // Danh sách các email đang được chọn (lưu trạng thái "selected")
    private val selectedEmails = mutableSetOf<Email>()
    private var isSelectionMode = false

    // Tham chiếu đến Activity để gọi hàm cập nhật Toolbar/Status Bar
    private lateinit var mainActivity: MainActivity

    inner class EmailViewHolder(private val binding: ItemEmailBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            // Lấy tham chiếu Activity
            binding.root.context.let {
                if (it is MainActivity) mainActivity = it
            }

            // 1. Xử lý sự kiện STAR (chỉ xảy ra khi không ở chế độ chọn)
            binding.btnStar.setOnClickListener {
                if (adapterPosition != RecyclerView.NO_POSITION && !isSelectionMode) {
                    val email = emails[adapterPosition]
                    email.isStarred = !email.isStarred
                    notifyItemChanged(adapterPosition)
                    Toast.makeText(binding.root.context, if (email.isStarred) "Đã đánh dấu sao" else "Đã bỏ đánh dấu sao", Toast.LENGTH_SHORT).show()
                }
            }

            // 2. Xử lý sự kiện CLICK (chọn/bỏ chọn item hoặc thoát chế độ chọn)
            binding.root.setOnClickListener {
                if (adapterPosition != RecyclerView.NO_POSITION) {
                    if (isSelectionMode) {
                        toggleSelection(emails[adapterPosition])
                    } else {
                        // Logic mở email
                        Toast.makeText(binding.root.context, "Mở email từ ${emails[adapterPosition].sender}", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            // 3. Xử lý Long Click để BẬT chế độ chọn
            binding.root.setOnLongClickListener {
                if (adapterPosition != RecyclerView.NO_POSITION && !isSelectionMode) {
                    isSelectionMode = true
                    toggleSelection(emails[adapterPosition])
                    true // Xử lý xong sự kiện
                } else {
                    false
                }
            }
        }

        fun bind(email: Email) {
            // Thiết lập nội dung
            binding.tvSender.text = email.sender
            binding.tvSubject.text = email.subject
            binding.tvContent.text = email.content
            binding.tvTimestamp.text = email.timestamp

            // Cập nhật icon Star
            updateStarIcon(email)

            // Cập nhật Avatar và chế độ chọn
            updateVisuals(email)
        }

        private fun updateStarIcon(email: Email) {
            val starIcon = if (email.isStarred) R.drawable.ic_star_filled else R.drawable.ic_star_outline
            binding.btnStar.setImageResource(starIcon)
        }

        private fun updateVisuals(email: Email) {
            val context = binding.root.context

            if (isSelectionMode && selectedEmails.contains(email)) {
                // CHẾ ĐỘ CHỌN: Item được chọn
                binding.ivAvatar.setImageResource(R.drawable.ic_check_mark)
                binding.emailItemLayout.setBackgroundColor(context.getColor(R.color.design_default_color_primary_light) or Color.parseColor("#F5F5F5")) // Màu xám nhạt
                binding.btnStar.visibility = View.INVISIBLE // Ẩn Star

            } else if (isSelectionMode && !selectedEmails.contains(email)) {
                // CHẾ ĐỘ CHỌN: Item không được chọn (vẫn hiện avatar tròn)
                binding.ivAvatar.setImageResource(R.drawable.circle_avatar)
                binding.emailItemLayout.setBackgroundColor(Color.TRANSPARENT)
                binding.btnStar.visibility = View.INVISIBLE // Ẩn Star

            } else {
                // CHẾ ĐỘ THƯỜNG
                // 1. Avatar chữ cái (để mô phỏng)
                binding.ivAvatar.setImageResource(R.drawable.circle_avatar)
                val avatarDrawable = binding.ivAvatar.drawable as GradientDrawable
                avatarDrawable.setColor(AppCompatResources.getColorStateList(context, email.avatarColor).defaultColor)

                // 2. Hiển thị chữ cái đầu tiên (Cần một TextView lồng vào ImageView trong layout thực tế
                //    hoặc dùng thư viện, ở đây ta dùng mẹo là set content description)

                // 3. Hiển thị/Ẩn Star
                binding.btnStar.visibility = View.VISIBLE
                binding.emailItemLayout.setBackgroundColor(Color.TRANSPARENT)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val binding = ItemEmailBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EmailViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        holder.bind(emails[position])
    }

    override fun getItemCount() = emails.size

    // Logic xử lý khi nhấp vào avatar/item để chọn
    private fun toggleSelection(email: Email) {
        if (selectedEmails.contains(email)) {
            selectedEmails.remove(email)
        } else {
            selectedEmails.add(email)
        }

        if (selectedEmails.isEmpty() && isSelectionMode) {
            isSelectionMode = false // Thoát chế độ chọn nếu không còn ai được chọn
            mainActivity.updateSelectionToolbar(0, false)
        } else if (isSelectionMode) {
            mainActivity.updateSelectionToolbar(selectedEmails.size, true)
        }

        notifyItemChanged(emails.indexOf(email))
    }
}