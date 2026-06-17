package com.fitforge.app.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fitforge.app.data.model.Visit
import kotlinx.coroutines.flow.Flow

@Dao
interface VisitDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVisit(visit: Visit): Long

    @Query("SELECT * FROM visits WHERE memberId = :memberId ORDER BY checkInTime DESC")
    fun getVisitsByMember(memberId: Int): Flow<List<Visit>>

    @Query("SELECT COUNT(*) FROM visits WHERE memberId = :memberId")
    fun getVisitCount(memberId: Int): Flow<Int>

    @Query("SELECT SUM(pointsEarned) FROM visits WHERE memberId = :memberId")
    fun getTotalPointsEarned(memberId: Int): Flow<Int?>
}
