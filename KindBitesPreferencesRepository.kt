package com.example.kindbites20.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.kindBitesDataStore by preferencesDataStore(name = "kindbites_preferences")

class KindBitesPreferencesRepository(
    private val context: Context
) {
    private object PreferencesKeys {
        val TOTAL_MEALS_SHARED = intPreferencesKey("total_meals_shared")
        val PERSONAL_MEALS_DONATED = intPreferencesKey("personal_meals_donated")
        val FAMILIES_HELPED = intPreferencesKey("families_helped")

        val MEAL_COUNT = stringPreferencesKey("meal_count")
        val DONATION_VENUE = stringPreferencesKey("donation_venue")
        val DONATION_RESULT = stringPreferencesKey("donation_result")

        val PAYMENT_SUCCESSFUL = booleanPreferencesKey("payment_successful")
        val PAYMENT_MESSAGE = stringPreferencesKey("payment_message")

        val SELECTED_CAMPAIGN = stringPreferencesKey("selected_campaign")
        val JOINED_VOLUNTEER_EVENT = stringPreferencesKey("joined_volunteer_event")
        val SELECTED_SHELTER = stringPreferencesKey("selected_shelter")

        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val PROFILE_MESSAGE = stringPreferencesKey("profile_message")
    }

    val kindBitesState: Flow<KindBitesUiState> = context.kindBitesDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            KindBitesUiState(
                totalMealsShared = preferences[PreferencesKeys.TOTAL_MEALS_SHARED] ?: 1250,
                personalMealsDonated = preferences[PreferencesKeys.PERSONAL_MEALS_DONATED] ?: 0,
                familiesHelped = preferences[PreferencesKeys.FAMILIES_HELPED] ?: 0,

                mealCount = preferences[PreferencesKeys.MEAL_COUNT] ?: "",
                donationVenue = preferences[PreferencesKeys.DONATION_VENUE]
                    ?: DataSource.donationVenues.first(),
                donationResult = preferences[PreferencesKeys.DONATION_RESULT] ?: "",

                cardNumber = "",
                paymentSuccessful = preferences[PreferencesKeys.PAYMENT_SUCCESSFUL] ?: false,
                paymentMessage = preferences[PreferencesKeys.PAYMENT_MESSAGE] ?: "",

                selectedCampaign = preferences[PreferencesKeys.SELECTED_CAMPAIGN] ?: "",
                joinedVolunteerEvent = preferences[PreferencesKeys.JOINED_VOLUNTEER_EVENT] ?: "",
                selectedShelter = preferences[PreferencesKeys.SELECTED_SHELTER] ?: "",

                notificationsEnabled = preferences[PreferencesKeys.NOTIFICATIONS_ENABLED] ?: true,
                profileMessage = preferences[PreferencesKeys.PROFILE_MESSAGE] ?: ""
            )
        }

    suspend fun saveState(state: KindBitesUiState) {
        context.kindBitesDataStore.edit { preferences ->
            preferences[PreferencesKeys.TOTAL_MEALS_SHARED] = state.totalMealsShared
            preferences[PreferencesKeys.PERSONAL_MEALS_DONATED] = state.personalMealsDonated
            preferences[PreferencesKeys.FAMILIES_HELPED] = state.familiesHelped

            preferences[PreferencesKeys.MEAL_COUNT] = state.mealCount
            preferences[PreferencesKeys.DONATION_VENUE] = state.donationVenue
            preferences[PreferencesKeys.DONATION_RESULT] = state.donationResult

            preferences[PreferencesKeys.PAYMENT_SUCCESSFUL] = state.paymentSuccessful
            preferences[PreferencesKeys.PAYMENT_MESSAGE] = state.paymentMessage

            preferences[PreferencesKeys.SELECTED_CAMPAIGN] = state.selectedCampaign
            preferences[PreferencesKeys.JOINED_VOLUNTEER_EVENT] = state.joinedVolunteerEvent
            preferences[PreferencesKeys.SELECTED_SHELTER] = state.selectedShelter

            preferences[PreferencesKeys.NOTIFICATIONS_ENABLED] = state.notificationsEnabled
            preferences[PreferencesKeys.PROFILE_MESSAGE] = state.profileMessage
        }
    }
}