package com.arogyanidhi.data.repository

import com.arogyanidhi.domain.EligibilityEngine
import com.arogyanidhi.domain.EligibilityResult
import com.arogyanidhi.domain.Hospital
import com.arogyanidhi.domain.Scheme
import com.arogyanidhi.domain.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HealthRepository(private val engine: EligibilityEngine) {
    private val savedResults = MutableStateFlow<List<EligibilityResult>>(emptyList())

    fun schemes(): List<Scheme> = LocalHealthCatalog.schemes

    fun hospitals(query: String = "", district: String = ""): List<Hospital> {
        return LocalHealthCatalog.hospitals.filter { hospital ->
            val queryMatch = query.isBlank() || hospital.name.contains(query, ignoreCase = true)
            val districtMatch = district.isBlank() || hospital.district.equals(district, ignoreCase = true)
            queryMatch && districtMatch
        }
    }

    fun evaluate(profile: UserProfile): List<EligibilityResult> {
        val results = schemes().map { engine.evaluate(profile, it) }.sortedByDescending { it.score }
        savedResults.value = results
        return results
    }

    fun previousResults(): StateFlow<List<EligibilityResult>> = savedResults.asStateFlow()

    fun documentsForEligibleResults(): Map<Scheme, List<com.arogyanidhi.domain.DocumentRequirement>> {
        return savedResults.value.filter { it.isEligible }.associate { it.scheme to it.scheme.documents }
    }
}
