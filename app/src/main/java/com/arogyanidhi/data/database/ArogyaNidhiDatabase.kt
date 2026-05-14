package com.arogyanidhi.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        UserProfileEntity::class,
        QuizResponseEntity::class,
        SchemeEntity::class,
        EligibilityResultEntity::class,
        HospitalEntity::class,
        DocumentChecklistEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ArogyaNidhiDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun schemeDao(): SchemeDao
    abstract fun eligibilityResultDao(): EligibilityResultDao
    abstract fun hospitalDao(): HospitalDao
    abstract fun documentChecklistDao(): DocumentChecklistDao

    companion object {
        @Volatile private var instance: ArogyaNidhiDatabase? = null

        fun getInstance(context: Context): ArogyaNidhiDatabase =
            instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    ArogyaNidhiDatabase::class.java,
                    "arogya_nidhi.db"
                ).build().also { instance = it }
            }
    }
}
