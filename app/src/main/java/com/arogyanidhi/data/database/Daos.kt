package com.arogyanidhi.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity): Long

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Int): UserEntity?

    @Update
    suspend fun updateUser(user: UserEntity)
}

@Dao
interface SchemeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(schemes: List<SchemeEntity>)

    @Query("SELECT * FROM schemes ORDER BY nameEn ASC")
    suspend fun getAllSchemes(): List<SchemeEntity>

    @Query("SELECT * FROM schemes WHERE id IN (:ids)")
    suspend fun getSchemesByIds(ids: List<Int>): List<SchemeEntity>
}

@Dao
interface EligibilityResultDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: EligibilityResultEntity): Long

    @Query("SELECT * FROM eligibility_results WHERE userId = :userId ORDER BY createdAt DESC")
    suspend fun getUserResults(userId: Int): List<EligibilityResultEntity>

    @Update
    suspend fun updateResult(result: EligibilityResultEntity)
}

@Dao
interface HospitalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(hospitals: List<HospitalEntity>)

    @Query("SELECT * FROM hospitals WHERE district = :district ORDER BY name ASC")
    suspend fun getHospitalsByDistrict(district: String): List<HospitalEntity>

    @Query("SELECT * FROM hospitals ORDER BY district ASC, name ASC")
    suspend fun getAllHospitals(): List<HospitalEntity>
}

@Dao
interface DocumentChecklistDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<DocumentChecklistEntity>)

    @Query("SELECT * FROM document_checklists WHERE resultId = :resultId")
    suspend fun getChecklistByResult(resultId: Int): List<DocumentChecklistEntity>

    @Update
    suspend fun updateChecklist(checklist: DocumentChecklistEntity)
}
