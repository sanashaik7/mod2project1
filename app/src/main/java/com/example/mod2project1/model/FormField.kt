package com.example.mod2project1.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class FormField(
    val fieldId: String,
    val type: String, // "text", "number", "dropdown"
    val label: String,
    val isRequired: Boolean = false,
    val options: List<String>? = null,
    val hint: String? = null
) : Parcelable
