package com.example.gmail

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gmail.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var emailAdapter: EmailAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Thiết lập Toolbar mặc định (tên app)
        supportActionBar?.title = "Inbox"

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val sampleEmails = Email.getSampleEmails()
        emailAdapter = EmailAdapter(sampleEmails)

        binding.rvEmails.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = emailAdapter
        }
    }

    // Hàm này được gọi từ Adapter để cập nhật thanh trạng thái
    fun updateSelectionToolbar(count: Int, inSelectionMode: Boolean) {
        if (inSelectionMode) {
            supportActionBar?.title = "$count selected"
            // TODO: Ở đây bạn có thể hiển thị các nút chức năng (Xóa, Archive...)
        } else {
            supportActionBar?.title = "Inbox"
            // TODO: Khôi phục các nút chức năng mặc định (Tìm kiếm, Menu...)
        }
    }
}