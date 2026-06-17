package com.fitforge.app.data.repository

import com.fitforge.app.data.database.MemberDao
import com.fitforge.app.data.database.VisitDao
import com.fitforge.app.data.model.Member
import com.fitforge.app.data.model.Visit
import kotlinx.coroutines.flow.Flow

class GymRepository(
    private val memberDao: MemberDao,
    private val visitDao: VisitDao
) {
    // Member operations
    val allMembers: Flow<List<Member>> = memberDao.getAllMembers()
    val memberCount: Flow<Int> = memberDao.getMemberCount()

    fun getMemberById(id: Int): Flow<Member?> = memberDao.getMemberById(id)

    suspend fun insertMember(member: Member): Long = memberDao.insertMember(member)

    suspend fun updateMember(member: Member) = memberDao.updateMember(member)

    suspend fun deleteMember(member: Member) = memberDao.deleteMember(member)

    suspend fun addPoints(memberId: Int, points: Int) = memberDao.addPoints(memberId, points)

    suspend fun deductPoints(memberId: Int, points: Int) = memberDao.deductPoints(memberId, points)

    // Visit operations
    fun getVisitsByMember(memberId: Int): Flow<List<Visit>> = visitDao.getVisitsByMember(memberId)

    fun getVisitCount(memberId: Int): Flow<Int> = visitDao.getVisitCount(memberId)

    suspend fun insertVisit(visit: Visit): Long = visitDao.insertVisit(visit)

    // Combined: Add visit + update points
    suspend fun checkIn(visit: Visit) {
        visitDao.insertVisit(visit)
        memberDao.addPoints(visit.memberId, visit.pointsEarned)
    }

    // Redeem reward: deduct points
    suspend fun redeemReward(memberId: Int, pointsCost: Int) {
        memberDao.deductPoints(memberId, pointsCost)
    }
}
