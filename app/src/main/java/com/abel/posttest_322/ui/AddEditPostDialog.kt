package com.abel.posttest_322.ui

import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import com.abel.posttest_322.R
import com.abel.posttest_322.data.Post

class AddEditPostDialog(
    private val context: Context,
    private val onSave: (Post) -> Unit,
    private val existingPost: Post? = null
) {
    private var selectedUri: Uri? = null

    fun show() {
        val dialog = Dialog(context)
        dialog.setContentView(R.layout.dialog_add_post)
        dialog.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

        val edtUser = dialog.findViewById<EditText>(R.id.edtUsername)
        val edtCaption = dialog.findViewById<EditText>(R.id.edtCaption)
        val ivPreview = dialog.findViewById<ImageView>(R.id.ivPreview)
        val btnImage = dialog.findViewById<Button>(R.id.btnPick)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)

        existingPost?.let {
            edtUser.setText(it.username)
            edtCaption.setText(it.caption)
            ivPreview.setImageURI(Uri.parse(it.imageUri))
            selectedUri = Uri.parse(it.imageUri)
        }

        btnImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            (context as Activity).startActivityForResult(intent, 100)
            AddEditPostDialogHolder.activeDialog = this
        }

        btnSave.setOnClickListener {
            val user = edtUser.text.toString()
            val caption = edtCaption.text.toString()
            val uri = selectedUri?.toString()

            if (user.isNotEmpty() && caption.isNotEmpty() && uri != null) {
                val post = existingPost?.apply {
                    username = user
                    this.caption = caption
                    imageUri = uri
                } ?: Post(username = user, caption = caption, imageUri = uri)
                onSave(post)
                dialog.dismiss()
            } else {
                Toast.makeText(context, "Isi semua kolom dulu", Toast.LENGTH_SHORT).show()
            }
        }

        dialog.show()
    }

    fun setImageUri(uri: Uri) {
        selectedUri = uri
    }
}

object AddEditPostDialogHolder {
    var activeDialog: AddEditPostDialog? = null
}