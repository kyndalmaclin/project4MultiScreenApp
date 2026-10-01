package com.example.newsbrowser

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

const val ARTICLE_EXTRA = "ARTICLE_EXTRA"

class ArticleAdapter(
    private val context: Context,
    private val articles: List<Article>
) : RecyclerView.Adapter<ArticleAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_article, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = articles.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(articles[position])
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView), View.OnClickListener {
        private val title = itemView.findViewById<TextView>(R.id.tvTitle)
        private val abstractText = itemView.findViewById<TextView>(R.id.tvAbstract)
        private val byline = itemView.findViewById<TextView>(R.id.tvByline)
        private val image = itemView.findViewById<ImageView>(R.id.ivThumb)

        init { itemView.setOnClickListener(this) }

        fun bind(article: Article) {
            title.text = article.title
            abstractText.text = article.abstract
            byline.text = article.byline
            Glide.with(context).load(article.thumbnailUrl).centerCrop().into(image)
        }

        override fun onClick(v: View?) {
            val article = articles[bindingAdapterPosition]
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra(ARTICLE_EXTRA, article)
            context.startActivity(intent)
        }
    }
}
