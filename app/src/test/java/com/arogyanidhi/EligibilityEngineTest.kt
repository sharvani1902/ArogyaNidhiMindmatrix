package com.arogyanidhi

import com.arogyanidhi.data.repository.LocalHealthCatalog
import com.arogyanidhi.domain.BplStatus
import com.arogyanidhi.domain.EligibilityEngine
import com.arogyanidhi.domain.UserProfile
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EligibilityEngineTest {
    private val engine = EligibilityEngine()
    private val pmjay = LocalHealthCatalog.schemes.first { it.id == 1 }

    @Test
    fun lowIncomeBplFamilyQualifiesForPmjay() {
        val profile = UserProfile(
            income = 180000.0,
            occupation = "Farmer",
            bplStatus = BplStatus.Yes,
            familySize = 5,
            genderHeadOfFamily = "Female",
            ageHeadOfFamily = 42,
            district = "Bengaluru Urban",
            state = "Karnataka"
        )

        assertTrue(engine.evaluate(profile, pmjay).isEligible)
    }

    @Test
    fun highIncomeNonBplFamilyDoesNotQualifyForPmjay() {
        val profile = UserProfile(
            income = 900000.0,
            occupation = "Self-employed",
            bplStatus = BplStatus.No,
            familySize = 3,
            genderHeadOfFamily = "Male",
            ageHeadOfFamily = 38,
            district = "Bengaluru Urban",
            state = "Karnataka"
        )

        assertFalse(engine.evaluate(profile, pmjay).isEligible)
    }
}
