package com.fitforge.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.fitforge.app.data.database.AppDatabase
import com.fitforge.app.data.model.Member
import com.fitforge.app.data.model.Visit
import com.fitforge.app.data.repository.GymRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class RewardItem(
    val name: String,
    val description: String,
    val pointsCost: Int,
    val emoji: String
)

class GymViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: GymRepository

    val allMembers: StateFlow<List<Member>>
    val memberCount: StateFlow<Int>

    // Snackbar / UI feedback
    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    // Available rewards
    val rewards = listOf(
        RewardItem(
            name = "Free Protein Shake",
            description = "A delicious post-workout protein shake",
            pointsCost = 50,
            emoji = "🥤"
        ),
        RewardItem(
            name = "Free PT Session",
            description = "One-on-one personal training session",
            pointsCost = 100,
            emoji = "🏋️"
        ),
        RewardItem(
            name = "Free 1-Month Extension",
            description = "Extend your membership by one month",
            pointsCost = 150,
            emoji = "🎫"
        )
    )

    init {
        val database = AppDatabase.getDatabase(application)
        repository = GymRepository(database.memberDao(), database.visitDao())

        allMembers = repository.allMembers
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        memberCount = repository.memberCount
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    }

    fun getMemberById(id: Int): Flow<Member?> = repository.getMemberById(id)

    fun getVisitsByMember(memberId: Int): Flow<List<Visit>> = repository.getVisitsByMember(memberId)

    fun getVisitCount(memberId: Int): Flow<Int> = repository.getVisitCount(memberId)

    fun addMember(name: String, email: String, phone: String) {
        viewModelScope.launch {
            val member = Member(name = name, email = email, phone = phone)
            repository.insertMember(member)
            _snackbarMessage.value = "Member registered successfully!"
        }
    }

    fun deleteMember(member: Member) {
        viewModelScope.launch {
            repository.deleteMember(member)
            _snackbarMessage.value = "Member deleted"
        }
    }

    fun checkIn(memberId: Int, workoutType: String, durationMinutes: Int) {
        viewModelScope.launch {
            val now = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
            val visit = Visit(
                memberId = memberId,
                checkInTime = now.format(formatter),
                workoutType = workoutType,
                durationMinutes = durationMinutes,
                pointsEarned = 10
            )
            repository.checkIn(visit)
            _snackbarMessage.value = "+10 points earned! 💪"
        }
    }

    fun redeemReward(memberId: Int, reward: RewardItem, currentPoints: Int) {
        viewModelScope.launch {
            if (currentPoints >= reward.pointsCost) {
                repository.redeemReward(memberId, reward.pointsCost)
                _snackbarMessage.value = "${reward.emoji} ${reward.name} redeemed!"
            } else {
                _snackbarMessage.value = "Not enough points! Need ${reward.pointsCost - currentPoints} more."
            }
        }
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }
}
