package com.example.kindbites20.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.kindbites20.data.DataSource
import com.example.kindbites20.data.KindBitesPreferencesRepository
import com.example.kindbites20.data.KindBitesUiState
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KindBitesViewModel(
    private val repository: KindBitesPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(KindBitesUiState())
    val uiState: StateFlow<KindBitesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.kindBitesState.collect { savedState ->

                val correctedFamiliesHelped = savedState.personalMealsDonated / 10

                val correctedState = savedState.copy(
                    cardNumber = _uiState.value.cardNumber,
                    familiesHelped = correctedFamiliesHelped
                )

                _uiState.value = correctedState

                if (savedState.familiesHelped != correctedFamiliesHelped) {
                    repository.saveState(correctedState)
                }
            }
        }
    }

    private fun updateState(
        persist: Boolean = true,
        transform: (KindBitesUiState) -> KindBitesUiState
    ) {
        val updatedState = transform(_uiState.value)
        _uiState.value = updatedState

        if (persist) {
            viewModelScope.launch {
                repository.saveState(updatedState)
            }
        }
    }

    fun updateMealCount(count: String) {
        val cleaned = count.filter { it.isDigit() }.take(4)

        updateState {
            it.copy(
                mealCount = cleaned,
                paymentSuccessful = false,
                paymentMessage = "",
                donationResult = ""
            )
        }
    }

    fun updateVenue(venue: String) {
        updateState {
            it.copy(
                donationVenue = venue,
                paymentSuccessful = false,
                paymentMessage = ""
            )
        }
    }

    fun updateCardNumber(number: String) {
        val cleaned = number.filter { it.isDigit() }.take(16)

        updateState(persist = false) {
            it.copy(
                cardNumber = cleaned,
                paymentMessage = ""
            )
        }
    }

    fun calculateDonation() {
        val meals = _uiState.value.mealCount.trim().toIntOrNull()

        updateState {
            if (meals != null && meals > 0) {
                val total = meals * DataSource.PRICE_PER_MEAL
                it.copy(
                    donationResult = "Donate $meals meal(s) = RM ${
                        String.format(Locale.US, "%.2f", total)
                    }",
                    paymentSuccessful = false,
                    paymentMessage = ""
                )
            } else {
                it.copy(
                    donationResult = "Please enter a valid number of meals, for example 5.",
                    paymentSuccessful = false,
                    paymentMessage = ""
                )
            }
        }
    }

    fun completePayment() {
        val currentState = _uiState.value
        val meals = currentState.mealCount.trim().toIntOrNull() ?: 0
        val cardDigits = currentState.cardNumber.filter { it.isDigit() }

        if (meals <= 0) {
            updateState {
                it.copy(
                    paymentSuccessful = false,
                    paymentMessage = "Please enter a valid number of meals before payment."
                )
            }
            return
        }

        if (cardDigits.length < 8) {
            updateState {
                it.copy(
                    paymentSuccessful = false,
                    paymentMessage = "Please enter a valid demo card number with at least 8 digits."
                )
            }
            return
        }

        val total = meals * DataSource.PRICE_PER_MEAL

        val updatedPersonalMealsDonated = currentState.personalMealsDonated + meals
        val updatedFamiliesHelped = updatedPersonalMealsDonated / 10

        updateState {
            it.copy(
                totalMealsShared = it.totalMealsShared + meals,
                personalMealsDonated = updatedPersonalMealsDonated,
                familiesHelped = updatedFamiliesHelped,
                donationResult = "Donate $meals meal(s) = RM ${
                    String.format(Locale.US, "%.2f", total)
                }",
                cardNumber = "",
                paymentSuccessful = true,
                paymentMessage = "Payment successful! Thank you for helping the community."
            )
        }
    }

    fun resetDonation() {
        updateState {
            it.copy(
                mealCount = "",
                donationVenue = DataSource.donationVenues.first(),
                donationResult = "",
                cardNumber = "",
                paymentSuccessful = false,
                paymentMessage = "",
                selectedCampaign = ""
            )
        }
    }

    fun selectCampaign(title: String) {
        updateState {
            it.copy(
                selectedCampaign = title,
                mealCount = "",
                donationResult = "",
                paymentSuccessful = false,
                paymentMessage = ""
            )
        }
    }

    fun joinVolunteer(title: String) {
        updateState {
            it.copy(
                joinedVolunteerEvent = "You joined: $title"
            )
        }
    }

    fun selectShelter(name: String, location: String) {
        updateState {
            it.copy(
                selectedShelter = "$name, $location"
            )
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        updateState {
            it.copy(
                notificationsEnabled = enabled,
                profileMessage = if (enabled) {
                    "Notifications turned on."
                } else {
                    "Notifications turned off."
                }
            )
        }
    }

    fun toggleDarkMode() {
        updateState {
            it.copy(
                darkModeEnabled = !it.darkModeEnabled
            )
        }
    }

    fun registerVolunteer(
        eventTitle: String,
        name: String,
        phone: String
    ) {
        updateState {
            it.copy(
                registeredVolunteerEvent = eventTitle,
                volunteerName = name,
                volunteerPhone = phone,
                joinedVolunteerEvent = "Registered for: $eventTitle"
            )
        }
    }

    fun showHelpMessage() {
        updateState {
            it.copy(
                profileMessage = "For support, contact KindBites Help Centre at support@kindbites.demo"
            )
        }
    }

    fun logoutDemo() {
        updateState {
            it.copy(
                personalMealsDonated = 0,
                familiesHelped = 0,
                mealCount = "",
                donationVenue = DataSource.donationVenues.first(),
                donationResult = "",
                cardNumber = "",
                paymentSuccessful = false,
                paymentMessage = "",
                selectedCampaign = "",
                joinedVolunteerEvent = "",
                selectedShelter = "",
                registeredVolunteerEvent = "",
                volunteerName = "",
                volunteerPhone = "",
                profileMessage = "You have logged out successfully."
            )
        }
    }

    companion object {
        fun provideFactory(
            repository: KindBitesPreferencesRepository
        ): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(KindBitesViewModel::class.java)) {
                        return KindBitesViewModel(repository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        }
    }
}