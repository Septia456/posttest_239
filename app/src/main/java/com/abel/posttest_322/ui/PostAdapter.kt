package com.abel.posttest_322.ui

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.abel.posttest_322.R
import com.abel.posttest_322.data.Post

class PostAdapter(
    private val onEdit: (Post) -> Unit,
    private val onDelete: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.ViewHolder>() {

    private var posts: List<Post> = emptyList()

    fun setData(newPosts: List<Post>) {
        posts = newPosts
        notifyDataSetChanged()
    }

    inner class ViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val username: TextView = view.findViewById(R.id.tvUsername)
        val caption: TextView = view.findViewById(R.id.tvCaption)
        val image: ImageView = view.findViewById(R.id.ivPost)
        val menu: ImageView = view.findViewById(R.id.ivMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val post = posts[position]

        holder.username.text = post.username
        holder.caption.text = post.caption
        holder.image.setImageURI(Uri.parse(post.imageUri))

        holder.menu.setOnClickListener {
            val popup = PopupMenu(holder.view.context, holder.menu)
            popup.inflate(R.menu.menu_post)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_edit -> { onEdit(post); true }
                    R.id.action_delete -> { onDelete(post); true }
                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int = posts.size
}