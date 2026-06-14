package com.example.kindbites20.ui

import android.content.Context
import android.content.Intent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.kindbites20.data.KindBitesPreferencesRepository
import com.example.kindbites20.data.KindBitesUiState
import com.example.kindbites20.ui.theme.AppTheme

enum class KindBitesScreen {
    Home,
    Donate,
    Payment,
    Impact,
    Campaigns,
    Volunteers,
    Shelters,
    Profile
}

private data class BottomNavItem(
    val screen: KindBitesScreen,
    val label: String,
    val icon: ImageVector
)

@Composable
fun KindBitesApp(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current

    val repository = remember {
        KindBitesPreferencesRepository(context.applicationContext)
    }

    val viewModel: KindBitesViewModel = viewModel(
        factory = KindBitesViewModel.provideFactory(repository)
    )

    val uiState by viewModel.uiState.collectAsState()

    val bottomItems = listOf(
        BottomNavItem(
            screen = KindBitesScreen.Home,
            label = "Home",
            icon = Icons.Default.Home
        ),
        BottomNavItem(
            screen = KindBitesScreen.Donate,
            label = "Donation",
            icon = Icons.Default.Favorite
        ),
        BottomNavItem(
            screen = KindBitesScreen.Impact,
            label = "Impact",
            icon = Icons.Default.VolunteerActivism
        ),
        BottomNavItem(
            screen = KindBitesScreen.Profile,
            label = "Profile",
            icon = Icons.Default.Person
        )
    )

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    fun navigateTopLevel(screen: KindBitesScreen) {
        navController.navigate(screen.name) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val showBottomBar = bottomItems.any { item ->
        item.screen.name == currentRoute
    }
    AppTheme(
        darkTheme = uiState.darkModeEnabled,
        dynamicColor = false
    ) {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        bottomItems.forEach { item ->
                            NavigationBarItem(
                                selected = currentRoute == item.screen.name,
                                onClick = { navigateTopLevel(item.screen) },
                                icon = {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.label
                                    )
                                },
                                label = {
                                    Text(item.label)
                                }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = KindBitesScreen.Home.name
            ) {
                composable(route = KindBitesScreen.Home.name) {
                    HomeScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        darkModeEnabled = uiState.darkModeEnabled,
                        onDarkModeToggle = viewModel::toggleDarkMode,
                        onMealInputChange = viewModel::updateMealCount,
                        onCalculateClick = viewModel::calculateDonation,
                        onGoDonate = {
                            navigateTopLevel(KindBitesScreen.Donate)
                        },
                        onGoCampaigns = {
                            navController.navigate(route = KindBitesScreen.Campaigns.name)
                        },
                        onGoVolunteers = {
                            navController.navigate(route = KindBitesScreen.Volunteers.name)
                        },
                        onGoShelters = {
                            navController.navigate(route = KindBitesScreen.Shelters.name)
                        },
                        onGoProfile = {
                            navigateTopLevel(KindBitesScreen.Profile)
                        }
                    )
                }

                composable(route = KindBitesScreen.Donate.name) {
                    DonateScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        onMealChange = viewModel::updateMealCount,
                        onVenueChange = viewModel::updateVenue,
                        onCalculateClick = viewModel::calculateDonation,
                        onCancelClick = {
                            navigateTopLevel(KindBitesScreen.Home)
                        },
                        onNextClick = {
                            viewModel.calculateDonation()
                            navController.navigate(KindBitesScreen.Payment.name)
                        }
                    )
                }

                composable(route = KindBitesScreen.Payment.name) {
                    PaymentScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        onCardNumberChange = viewModel::updateCardNumber,
                        onPayClick = viewModel::completePayment,
                        onCancelClick = {
                            navController.navigateUp()
                        },
                        onViewImpactClick = {
                            navigateTopLevel(KindBitesScreen.Impact)
                        },
                        onNewDonationClick = {
                            viewModel.resetDonation()

                            navController.navigate(KindBitesScreen.Donate.name) {
                                popUpTo(KindBitesScreen.Home.name) {
                                    inclusive = false
                                }
                                launchSingleTop = true
                                restoreState = false
                            }
                        }
                    )
                }

                composable(route = KindBitesScreen.Impact.name) {
                    ImpactScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        onShareClick = {
                            shareImpact(context, uiState)
                        },
                        onDonateAgainClick = {
                            viewModel.resetDonation()
                            navigateTopLevel(KindBitesScreen.Donate)
                        }
                    )
                }

                composable(route = KindBitesScreen.Campaigns.name) {
                    CampaignsScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        onSupportClick = { campaignTitle ->
                            viewModel.selectCampaign(campaignTitle)
                            navigateTopLevel(KindBitesScreen.Donate)
                        },
                        onBackClick = {
                            if (!navController.navigateUp()) {
                                navigateTopLevel(KindBitesScreen.Home)
                            }
                        }
                    )
                }

                composable(route = KindBitesScreen.Volunteers.name) {
                    VolunteerScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        onRegisterClick = { title, name, phone ->
                            viewModel.registerVolunteer(title, name, phone)
                        },
                        onBackClick = {
                            if (!navController.navigateUp()) {
                                navigateTopLevel(KindBitesScreen.Home)
                            }
                        }
                    )
                }

                composable(route = KindBitesScreen.Shelters.name) {
                    NearbySheltersScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        onShelterClick = viewModel::selectShelter,
                        onBackClick = {
                            if (!navController.navigateUp()) {
                                navigateTopLevel(KindBitesScreen.Home)
                            }
                        }
                    )
                }

                composable(route = KindBitesScreen.Profile.name) {
                    ProfileScreen(
                        uiState = uiState,
                        contentPadding = innerPadding,
                        onNotificationsChange = viewModel::setNotificationsEnabled,
                        onHelpClick = viewModel::showHelpMessage,
                        onLogoutClick = {
                            viewModel.logoutDemo()
                            navigateTopLevel(KindBitesScreen.Home)
                        }
                    )
                }
            }
        }
    }
}

private fun shareImpact(
    context: Context,
    uiState: KindBitesUiState
) {
    val shareText = """
        KindBites Impact 💛
        
        Meals donated: ${uiState.personalMealsDonated}
        Families helped: ${uiState.familiesHelped}
        Total meals shared by community: ${uiState.totalMealsShared}
    """.trimIndent()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, shareText)
    }

    context.startActivity(
        Intent.createChooser(intent, "Share KindBites Impact")
    )
}