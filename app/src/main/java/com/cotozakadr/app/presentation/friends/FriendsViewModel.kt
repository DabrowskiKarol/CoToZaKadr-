package com.cotozakadr.app.presentation.friends

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.R
import com.cotozakadr.app.domain.model.Friend
import com.cotozakadr.app.domain.repository.FriendsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class FriendsViewModel @Inject constructor(
    private val friendsRepository: FriendsRepository,
) : ViewModel() {
    private val internalState = MutableStateFlow(FriendsUiState())

    val state: StateFlow<FriendsUiState> = combine(
        friendsRepository.observeFriends(),
        internalState,
    ) { friends, local ->
        local.copy(friends = friends)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FriendsUiState())

    fun updateUsername(username: String) {
        internalState.update { it.copy(usernameInput = username, feedbackRes = null) }
    }

    fun addFriend() {
        viewModelScope.launch {
            val result = friendsRepository.addFriend(internalState.value.usernameInput.trim())
            internalState.update {
                it.copy(
                    usernameInput = if (result.isSuccess) "" else it.usernameInput,
                    feedbackRes = if (result.isSuccess) R.string.friend_added else R.string.error_empty_username,
                )
            }
        }
    }
}

data class FriendsUiState(
    val friends: List<Friend> = emptyList(),
    val usernameInput: String = "",
    val feedbackRes: Int? = null,
)
