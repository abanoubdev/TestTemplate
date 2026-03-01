package com.testtemplate.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity
data class Post(
    val userId: Int,
    @PrimaryKey val id: Int,
    @ColumnInfo val title: String?,
    @ColumnInfo val body: String?
)