package com.goaltracker.android.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.goaltracker.android.domain.model.GoalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalEntityDao {

    @Query("SELECT * FROM GoalEntity")
    fun getAll(): Flow<List<GoalEntity>>

    @Query("SELECT * FROM GoalEntity WHERE id = :id")
    suspend fun getById(id: Long): GoalEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(goalEntity: GoalEntity)

    @Query(
        "UPDATE GoalEntity SET name = :name, deadline = :deadline, milestones = :milestones WHERE id = :id"
    )
    suspend fun update(
        id: Long, name: String, deadline: String, milestones: String
    )

    @Query("DELETE FROM GoalEntity WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM GoalEntity")
    suspend fun deleteAll()


}