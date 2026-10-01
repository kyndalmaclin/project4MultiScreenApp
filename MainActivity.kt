package com.example.newsbrowser

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.TextHttpResponseHandler
import kotlinx.serialization.json.Json
import okhttp3.Headers

private const val TAG = "MainActivity"
// TODO: paste your key from developer.nytimes.com (enable the Top Stories API)
private const val API_KEY = "YOUR_NYT_API_KEY"
private const val TOP_STORIES_URL =
    "https://api.nytimes.com/svc/topstories/v2/home.json?api-key=$API_KEY"

class MainActivity : AppCompatActivity() {

    private val articles = mutableListOf<Article>()
    private lateinit var adapter: ArticleAdapter
    private val json = Json { ignoreUnknownKeys = true; isLenient = true }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.rvArticles)
        adapter = ArticleAdapter(this, articles)
        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(this)

        fetchArticles()
    }

    private fun fetchArticles() {
        AsyncHttpClient().get(TOP_STORIES_URL, object : TextHttpResponseHandler() {
            override fun onFailure(statusCode: Int, headers: Headers?, response: String?, throwable: Throwable?) {
                Log.e(TAG, "Request failed: $statusCode $response", throwable)
            }

            override fun onSuccess(statusCode: Int, headers: Headers, response: String) {
                try {
                    val parsed = json.decodeFromString<TopStoriesResponse>(response)
                    parsed.results?.let {
                        articles.addAll(it)
                        adapter.notifyDataSetChanged()
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "Parse error", e)
                }
            }
        })
    }
}
