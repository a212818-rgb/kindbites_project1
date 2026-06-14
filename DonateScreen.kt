package com.example.kindbites20.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.kindbites20.data.DataSource
import com.example.kindbites20.data.KindBitesUiState

@Composable
fun DonateScreen(
    uiState: KindBitesUiState,
    contentPadding: PaddingValues,
    onMealChange: (String) -> Unit,
    onVenueChange: (String) -> Unit,
    onCalculateClick: () -> Unit,
    onNextClick: () -> Unit,
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var venueMenuExpanded by remember { mutableStateOf(false) }

    val validMeals = (uiState.mealCount.toIntOrNull() ?: 0) > 0

    Column(
        modifier = modifier
            .fillMaxHeight()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Donation Form",
            style = MaterialTheme.typography.headlineMedium
        )

        if (uiState.selectedCampaign.isNotBlank()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Text(
                    text = "Selected Campaign: ${uiState.selectedCampaign}",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Text(
                text = "1 Meal = RM3.50",
                modifier = Modifier.padding(12.dp),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        OutlinedTextField(
            value = uiState.mealCount,
            onValueChange = onMealChange,
            label = { Text("Number of Meals") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { venueMenuExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Venue: ${uiState.donationVenue}")
            }

            DropdownMenu(
                expanded = venueMenuExpanded,
                onDismissRequest = { venueMenuExpanded = false }
            ) {
                DataSource.donationVenues.forEach { venue ->
                    DropdownMenuItem(
                        text = { Text(venue) },
                        onClick = {
                            onVenueChange(venue)
                            venueMenuExpanded = false
                        }
                    )
                }
            }
        }

        Button(
            onClick = onCalculateClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Donation")
        }

        if (uiState.donationResult.isNotBlank()) {
            Text(
                text = uiState.donationResult,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Button(
            onClick = onNextClick,
            enabled = validMeals,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Next to Payment")
        }

        Button(
            onClick = onCancelClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }
    }
}