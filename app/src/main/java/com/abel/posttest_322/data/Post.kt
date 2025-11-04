package com.abel.posttest_322.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class Post(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    var username: String,
    var caption: String,
    var imageUri: String
)