package com.arogyanidhi.domain

data class UserProfile(
    val income: Double,
    val occupation: String,
    val bplStatus: BplStatus,
    val familySize: Int,
    val genderHeadOfFamily: String,
    val ageHeadOfFamily: Int,
    val district: String,
    val state: String
)

enum class BplStatus { Yes, No, NotSure }

data class Scheme(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val maxIncomeLimit: Double?,
    val minFamilySize: Int?,
    val bplRequired: Boolean,
    val tags: List<String>,
    val documents: List<DocumentRequirement>,
    val benefits: List<String>,
    val applyUrl: String
)

data class EligibilityResult(
    val scheme: Scheme,
    val isEligible: Boolean,
    val score: Float,
    val reason: String,
    val matchedCriteria: List<String>
)

data class DocumentRequirement(
    val nameEn: String,
    val nameHi: String,
    val importance: Importance,
    val completed: Boolean = false
)

enum class Importance { Mandatory, Recommended, Optional }

data class Hospital(
    val id: Int,
    val name: String,
    val address: String,
    val district: String,
    val state: String,
    val latitude: Double,
    val longitude: Double,
    val phoneNumber: String,
    val acceptedSchemeIds: List<Int>,
    val rating: Float?
)
