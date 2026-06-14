package com.example.kindbites20.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.kindbites20.R
import com.example.kindbites20.data.KindBitesUiState

@Composable
fun HomeScreen(
    uiState: KindBitesUiState,
    contentPadding: PaddingValues,
    darkModeEnabled: Boolean,
    onDarkModeToggle: () -> Unit,
    onMealInputChange: (String) -> Unit,
    onCalculateClick: () -> Unit,
    onGoDonate: () -> Unit,
    onGoCampaigns: () -> Unit,
    onGoVolunteers: () -> Unit,
    onGoShelters: () -> Unit,
    onGoProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    var storyExpanded by rememberSaveable { mutableStateOf(false) }

    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(contentPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // HEADER
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "KindBites Logo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "KindBites",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onBackground
                )

                Text(
                    text = "Let’s spread kindness today 💛",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onBackground.copy(alpha = 0.75f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = onDarkModeToggle,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = if (darkModeEnabled) {
                        Icons.Default.LightMode
                    } else {
                        Icons.Default.DarkMode
                    },
                    contentDescription = "Toggle Dark Mode",
                    tint = colorScheme.onBackground
                )
            }
        }

        // MAIN DONATION CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.primaryContainer
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Meals Shared Today",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onPrimaryContainer
                )

                Text(
                    text = uiState.totalMealsShared.toString(),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onPrimaryContainer
                )

                OutlinedTextField(
                    value = uiState.mealCount,
                    onValueChange = onMealInputChange,
                    placeholder = {
                        Text("How many meals do you want to donate today?")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    singleLine = false,
                    minLines = 2
                )

                Button(
                    onClick = onCalculateClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorScheme.primary,
                        contentColor = colorScheme.onPrimary
                    )
                ) {
                    Text(
                        text = "Calculate Donation",
                        fontWeight = FontWeight.Bold
                    )
                }

                if (uiState.donationResult.isNotBlank()) {
                    Text(
                        text = uiState.donationResult,
                        style = MaterialTheme.typography.bodySmall,
                        color = colorScheme.onPrimaryContainer
                    )
                }

                Button(
                    onClick = onGoDonate,
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorScheme.surfaceContainerLowest,
                        contentColor = colorScheme.onSurface
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 26.dp,
                        vertical = 12.dp
                    )
                ) {
                    Text(
                        text = "Donate a Meal →",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HomeNavButton(
                text = "Volunteer",
                modifier = Modifier.weight(2f),
                onClick = onGoVolunteers
            )

            HomeNavButton(
                text = "Foodbank",
                modifier = Modifier.weight(2f),
                onClick = onGoShelters
            )

            HomeNavButton(
                text = "Campaign",
                modifier = Modifier.weight(2f),
                onClick = onGoCampaigns
            )
        }

        // IMPACT SECTION
        Text(
            text = "Your Impact",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HomeImpactCard(
                label = "Meals",
                value = uiState.personalMealsDonated.toString(),
                isMealsCard = true,
                modifier = Modifier.weight(1f)
            )

            HomeImpactCard(
                label = "Families",
                value = uiState.familiesHelped.toString(),
                isMealsCard = false,
                modifier = Modifier.weight(1f)
            )
        }

        // STORIES SECTION
        Text(
            text = "Stories",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    storyExpanded = !storyExpanded
                }
                .animateContentSize(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.tertiaryContainer
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Helping families in Malaysia 🇲🇾",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onTertiaryContainer
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (storyExpanded) {
                        "Your donations help provide meals to families across Malaysia. Small support can still create meaningful impact."
                    } else {
                        "Tap to read more..."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onTertiaryContainer,
                    maxLines = if (storyExpanded) Int.MAX_VALUE else 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun HomeNavButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme

    FilledTonalButton(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = 46.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = colorScheme.primaryContainer,
            contentColor = colorScheme.onPrimaryContainer
        ),
        contentPadding = PaddingValues(
            horizontal = 6.dp,
            vertical = 10.dp
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun HomeImpactCard(
    label: String,
    value: String,
    isMealsCard: Boolean,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme

    val containerColor = if (isMealsCard) {
        colorScheme.tertiaryContainer
    } else {
        colorScheme.secondaryContainer
    }

    val contentColor = if (isMealsCard) {
        colorScheme.onTertiaryContainer
    } else {
        colorScheme.onSecondaryContainer
    }

    Card(
        modifier = modifier.defaultMinSize(minHeight = 88.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = contentColor.copy(alpha = 0.75f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = contentColor
            )
        }
    }
}