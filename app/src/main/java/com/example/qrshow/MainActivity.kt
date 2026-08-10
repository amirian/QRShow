package com.example.qrshow

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.qrshow.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        handleIncomingIntent(intent)

        binding.btnGenerate.setOnClickListener {
            val inputText = binding.etInputText.text.toString().trim()
            if (inputText.isNotEmpty()) {
                displayQRCode(inputText)
            } else {
                Toast.makeText(this, "لطفاً متنی وارد کنید", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIncomingIntent(intent)
    }

    private fun handleIncomingIntent(intent: Intent?) {
        if (intent?.action == Intent.ACTION_SEND && intent.type == "text/plain") {
            val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)
            if (!sharedText.isNullOrEmpty()) {
                binding.etInputText.setText(sharedText)
                displayQRCode(sharedText)
            }
        }
    }

    private fun displayQRCode(text: String) {
        val bitmap = QRCodeGenerator.generateQRCode(text)
        if (bitmap != null) {
            binding.ivQrCode.setImageBitmap(bitmap)
            binding.ivQrCode.visibility = View.VISIBLE
            binding.tvPlaceholder.visibility = View.GONE
        }
    }
}
