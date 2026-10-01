package com.example.newsbrowser

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val article = intent.getSerializableExtra(ARTICLE_EXTRA) as? Article ?: run {
            finish(); return
        }

        findViewById<TextView>(R.id.tvDetailTitle).text = article.title
        findViewById<TextView>(R.id.tvDetailByline).text = article.byline
        findViewById<TextView>(R.id.tvDetailAbstract).text = article.abstract
        findViewById<TextView>(R.id.tvDetailMeta).text =
            listOfNotNull(article.section?.replaceFirstChar { it.uppercase() },
                article.publishedDate?.take(10)).joinToString(" • ")

        Glide.with(this).load(article.thumbnailUrl).centerCrop()
            .into(findViewById<ImageView>(R.id.ivDetailImage))

        findViewById<Button>(R.id.btnRead).setOnClickListener {
            article.url?.let { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(it))) }
        }
    }
}
