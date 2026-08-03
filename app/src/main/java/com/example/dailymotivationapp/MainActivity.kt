package com.example.dailymotivationapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuote: TextView
    private lateinit var tvAuthor: TextView
    private lateinit var btnNewQuote: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvQuote = findViewById(R.id.tvQuote)
        tvAuthor = findViewById(R.id.tvAuthor)
        btnNewQuote = findViewById(R.id.btnNewQuote)
        progressBar = findViewById(R.id.progressBar)

        btnNewQuote.setOnClickListener {
            getQuote()
        }

        getQuote()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }

    private fun getQuote() {

        progressBar.visibility = View.VISIBLE

        RetrofitClient.apiService.getRandomQuote()
            .enqueue(object : Callback<List<QuoteResponse>> {

                override fun onResponse(
                    call: Call<List<QuoteResponse>>,
                    response: Response<List<QuoteResponse>>
                ) {

                    progressBar.visibility = View.GONE

                    if (response.isSuccessful && response.body() != null) {

                        val quote = response.body()!!.first()

                        tvQuote.text = quote.q
                        tvAuthor.text = "- ${quote.a}"
                    }
                }

                override fun onFailure(
                    call: Call<List<QuoteResponse>>,
                    t: Throwable
                ) {

                    progressBar.visibility = View.GONE
                    tvQuote.text = "Failed to load quote."
                    tvAuthor.text = ""
                }
            })
    }
}