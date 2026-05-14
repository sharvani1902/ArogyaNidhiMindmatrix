package com.arogyanidhi.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val phoneNumber: String,
    val email: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val lastUpdated: Long = System.currentTimeMillis(),
    val preferredLanguage: String = "en",
    val profileCompleted: Boolean = false
)

@Entity(tableName = "user_profiles")
data class UserProfileEntity(
    @PrimaryKey val userId: Int,
    val income: Double,
    val incomeCategory: String,
    val occupation: String,
    val bplStatus: String,
    val familySize: Int,
    val genderHeadOfFamily: String,
    val ageHeadOfFamily: Int,
    val district: String,
    val state: String,
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_responses")
data class QuizResponseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val questionId: String,
    val answer: String,
    val answerValue: Double? = null,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "schemes")
data class SchemeEntity(
    @PrimaryKey val id: Int,
    val nameEn: String,
    val nameHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val categoryId: Int,
    val minIncomeLimit: Double? = null,
    val maxIncomeLimit: Double? = null,
    val minFamilySize: Int? = null,
    val maxFamilySize: Int? = null,
    val bplRequired: Boolean,
    val requiredDocuments: String,
    val benefits: String,
    val icon: String? = null
)

@Entity(tableName = "eligibility_results")
data class EligibilityResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val quizResponseId: Int,
    val schemeId: Int,
    val isEligible: Boolean,
    val eligibilityScore: Float,
    val reason: String,
    val createdAt: Long = System.currentTimeMillis(),
    val isBookmarked: Boolean = false
)

@Entity(tableName = "hospitals")
data class HospitalEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val address: String,
    val district: String,
    val state: String,
    val latitude: Double,
    val longitude: Double,
    val phoneNumber: String,
    val acceptedSchemes: String,
    val rating: Float? = null,
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "document_checklists")
data class DocumentChecklistEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val resultId: Int,
    val documentName: String,
    val documentNameHi: String,
    val isCompleted: Boolean = false,
    val importance: String,
    val notes: String? = null,
    val lastUpdated: Long = System.currentTimeMillis()
)
