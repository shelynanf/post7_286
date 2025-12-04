package com.shely.post7

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val title: String?,
    val originalTitle: String?,
    val releaseDate: String?,
    val description: String?,
    val cover: String?,
    val number: Int?,
    val pages : Int?,
) : Parcelable