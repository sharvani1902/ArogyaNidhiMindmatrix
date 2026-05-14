package com.arogyanidhi.data

import android.content.Context
import com.arogyanidhi.data.database.ArogyaNidhiDatabase
import com.arogyanidhi.data.repository.HealthRepository
import com.arogyanidhi.domain.EligibilityEngine

class AppContainer(context: Context) {
    val database: ArogyaNidhiDatabase = ArogyaNidhiDatabase.getInstance(context)
    val eligibilityEngine = EligibilityEngine()
    val healthRepository = HealthRepository(eligibilityEngine)
}
