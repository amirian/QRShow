package com.example.qrshow

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.method.LinkMovementMethod
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.HtmlCompat
import com.example.qrshow.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupFooter()
        setupTextWatcher()

        if (savedInstanceState != null) {
            val savedText = savedInstanceState.getString("input_text")
            if (!savedText.isNullOrEmpty()) {
                binding.etInputText.setText(savedText)
                displayQRCode(savedText)
            }
        } else {
            handleIncomingIntent(intent)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("input_text", binding.etInputText.text.toString())
    }

    private fun setupFooter() {
        binding.tvFooter.text = HtmlCompat.fromHtml(getString(R.string.footer_text), HtmlCompat.FROM_HTML_MODE_COMPACT)
        binding.tvFooter.movementMethod = LinkMovementMethod.getInstance()
    }

    private fun setupTextWatcher() {
        binding.etInputText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val text = s.toString().trim()
                if (text.isNotEmpty()) {
                    displayQRCode(text)
                } else {
                    binding.ivQrCode.visibility = View.GONE
                    binding.tvPlaceholder.visibility = View.VISIBLE
                }
            }
        })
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
