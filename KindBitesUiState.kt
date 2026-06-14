package com.example.kindbites20.data

data class KindBitesUiState(
    val totalMealsShared: Int = 1250,
    val personalMealsDonated: Int = 0,
    val familiesHelped: Int = 0,

    val mealCount: String = "",
    val donationVenue: String = DataSource.donationVenues.first(),
    val donationResult: String = "",

    val cardNumber: String = "",
    val paymentSuccessful: Boolean = false,
    val paymentMessage: String = "",

    val selectedCampaign: String = "",
    val joinedVolunteerEvent: String = "",
    val selectedShelter: String = "",

    val registeredVolunteerEvent: String = "",
    val volunteerName: String = "",
    val volunteerPhone: String = "",

    val notificationsEnabled: Boolean = true,
    val darkModeEnabled: Boolean = false,
    val profileMessage: String = ""
)