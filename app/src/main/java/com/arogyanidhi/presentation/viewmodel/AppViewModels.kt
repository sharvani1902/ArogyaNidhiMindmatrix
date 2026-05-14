package com.arogyanidhi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.arogyanidhi.data.repository.HealthRepository
import com.arogyanidhi.domain.BplStatus
import com.arogyanidhi.domain.EligibilityResult
import com.arogyanidhi.domain.Hospital
import com.arogyanidhi.domain.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class QuizState(
    val step: Int = 0,
    val income: String = "",
    val occupation: String = "Farmer",
    val bplStatus: BplStatus = BplStatus.NotSure,
    val familySize: Int = 4,
    val gender: String = "Female",
    val age: String = "35",
    val district: String = "Bengaluru Urban",
    val state: String = "Karnataka",
    val results: List<EligibilityResult> = emptyList()
)

class QuizViewModel(private val repository: HealthRepository) : ViewModel() {
    private val _state = MutableStateFlow(QuizState())
    val state: StateFlow<QuizState> = _state.asStateFlow()

    fun updateIncome(value: String) = _state.update { it.copy(income = value.filter(Char::isDigit)) }
    fun updateOccupation(value: String) = _state.update { it.copy(occupation = value) }
    fun updateBplStatus(value: BplStatus) = _state.update { it.copy(bplStatus = value) }
    fun updateFamilySize(value: Int) = _state.update { it.copy(familySize = value.coerceIn(1, 12)) }
    fun updateGender(value: String) = _state.update { it.copy(gender = value) }
    fun updateAge(value: String) = _state.update { it.copy(age = value.filter(Char::isDigit).take(3)) }
    fun updateDistrict(value: String) = _state.update { it.copy(district = value) }
    fun next() = _state.update { it.copy(step = (it.step + 1).coerceAtMost(4)) }
    fun previous() = _state.update { it.copy(step = (it.step - 1).coerceAtLeast(0)) }

    fun submit() {
        val current = state.value
        val profile = UserProfile(
            income = current.income.toDoubleOrNull() ?: 0.0,
            occupation = current.occupation,
            bplStatus = current.bplStatus,
            familySize = current.familySize,
            genderHeadOfFamily = current.gender,
            ageHeadOfFamily = current.age.toIntOrNull() ?: 35,
            district = current.district,
            state = current.state
        )
        _state.update { it.copy(results = repository.evaluate(profile)) }
    }
}

class ResultsViewModel(private val repository: HealthRepository) : ViewModel() {
    val results: StateFlow<List<EligibilityResult>> = repository.previousResults()
    fun documents() = repository.documentsForEligibleResults()
}

class HospitalViewModel(private val repository: HealthRepository) : ViewModel() {
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    fun updateQuery(value: String) {
        _query.value = value
    }

    fun hospitals(): List<Hospital> = repository.hospitals(query.value)
}
