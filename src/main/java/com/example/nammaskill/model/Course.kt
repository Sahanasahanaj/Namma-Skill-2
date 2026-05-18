
package com.example.nammaskill.model

data class Course(
    val id: String = "",
    val title: String = "",
    val trade: String = "",
    val duration: String = "",
    val district: String = "",
    val eligibility: String = "",
    val startDate: String = "",
    val description: String = "",
    val jobGuarantee: Boolean = false
)
