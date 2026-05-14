package com.arogyanidhi.domain

class EligibilityEngine {
    fun evaluate(profile: UserProfile, scheme: Scheme): EligibilityResult {
        val matched = mutableListOf<String>()
        var score = 35f

        val incomeLimit = scheme.maxIncomeLimit
        if (incomeLimit == null || profile.income <= incomeLimit) {
            score += 30f
            matched += "Income is within the scheme limit"
        }

        if (!scheme.bplRequired || profile.bplStatus == BplStatus.Yes) {
            score += 20f
            matched += if (scheme.bplRequired) "BPL status matches" else "BPL card is not mandatory"
        }

        val minFamilySize = scheme.minFamilySize
        if (minFamilySize == null || profile.familySize >= minFamilySize) {
            score += 15f
            matched += "Family size criteria is satisfied"
        }

        val finalScore = score.coerceIn(0f, 100f)
        val eligible = finalScore >= 80f
        val reason = if (eligible) {
            "You meet the main income, BPL, and household criteria for ${scheme.nameEn}."
        } else {
            "Some key eligibility criteria may not be met. Check income limit, BPL requirement, and family size."
        }

        return EligibilityResult(
            scheme = scheme,
            isEligible = eligible,
            score = finalScore,
            reason = reason,
            matchedCriteria = matched
        )
    }
}
