package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.*
import com.example.data.local.InitialData
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.RSBBTheme
import com.example.ui.viewmodel.RSBBViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: RSBBViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()
            val language by viewModel.appLanguage.collectAsStateWithLifecycle()
            val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()

            val donors by viewModel.allDonors.collectAsStateWithLifecycle()
            val bloodRequests by viewModel.allBloodRequests.collectAsStateWithLifecycle()
            val events by viewModel.allEvents.collectAsStateWithLifecycle()
            val stories by viewModel.allSuccessStories.collectAsStateWithLifecycle()
            val blogs by viewModel.allBlogPosts.collectAsStateWithLifecycle()
            val volunteerApps by viewModel.allVolunteerApps.collectAsStateWithLifecycle()

            val selectedBloodGroupFilter by viewModel.selectedBloodGroupFilter.collectAsStateWithLifecycle()
            val selectedDistrictFilter by viewModel.selectedDistrictFilter.collectAsStateWithLifecycle()
            val availableOnlyFilter by viewModel.availableOnlyFilter.collectAsStateWithLifecycle()
            val selectedRequestEmergencyFilter by viewModel.selectedRequestEmergencyFilter.collectAsStateWithLifecycle()
            val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()
            val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()

            val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
            val scope = rememberCoroutineScope()
            val snackbarHostState = remember { SnackbarHostState() }

            LaunchedEffect(snackbarMessage) {
                snackbarMessage?.let { msg ->
                    snackbarHostState.showSnackbar(msg)
                    viewModel.clearSnackbar()
                }
            }

            RSBBTheme(darkTheme = isDarkTheme) {
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        RSBBDrawerContent(
                            currentScreen = currentScreen,
                            language = language,
                            onSelectScreen = { screen ->
                                viewModel.navigateTo(screen)
                            },
                            onCloseDrawer = {
                                scope.launch { drawerState.close() }
                            }
                        )
                    }
                ) {
                    Scaffold(
                        topBar = {
                            RSBBTopAppBar(
                                language = language,
                                isDarkTheme = isDarkTheme,
                                onMenuClick = {
                                    scope.launch { drawerState.open() }
                                },
                                onLanguageToggle = { viewModel.toggleLanguage() },
                                onThemeToggle = { viewModel.toggleTheme() },
                                onEmergencyCall = {
                                    try {
                                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+8801700001111"))
                                        startActivity(intent)
                                    } catch (e: Exception) {
                                        Toast.makeText(this@MainActivity, "Emergency Hotline: +8801700-001111", Toast.LENGTH_LONG).show()
                                    }
                                }
                            )
                        },
                        bottomBar = {
                            RSBBCustomBottomNav(
                                currentScreen = currentScreen,
                                language = language,
                                onSelectScreen = { screen ->
                                    viewModel.navigateTo(screen)
                                }
                            )
                        },
                        snackbarHost = { SnackbarHost(snackbarHostState) },
                        modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            Crossfade(targetState = currentScreen, label = "screen_transition") { screen ->
                                when (screen) {
                                    NavigationScreen.HOME -> HomeScreen(
                                        language = language,
                                        bloodRequests = bloodRequests,
                                        events = events,
                                        stories = stories,
                                        onNavigate = { viewModel.navigateTo(it) },
                                        onRequestBloodClick = { viewModel.navigateTo(NavigationScreen.BLOOD_REQUEST) },
                                        onBecomeDonorClick = { viewModel.navigateTo(NavigationScreen.BECOME_DONOR) },
                                        onVolunteerClick = { viewModel.navigateTo(NavigationScreen.VOLUNTEER) }
                                    )

                                    NavigationScreen.BLOOD_REQUEST -> BloodRequestScreen(
                                        language = language,
                                        requests = bloodRequests,
                                        selectedEmergencyFilter = selectedRequestEmergencyFilter,
                                        onEmergencyFilterChange = { viewModel.setRequestEmergencyFilter(it) },
                                        onSubmitRequest = { pName, bg, units, hosp, dist, upazila, rDate, contact, level, notes ->
                                            viewModel.submitBloodRequest(pName, bg, units, hosp, dist, upazila, rDate, contact, level, notes)
                                        },
                                        onStatusChange = { reqId, newStatus ->
                                            viewModel.updateRequestStatus(reqId, newStatus)
                                        }
                                    )

                                    NavigationScreen.DONOR_DIRECTORY -> DonorDirectoryScreen(
                                        language = language,
                                        donors = donors,
                                        selectedBloodGroup = selectedBloodGroupFilter,
                                        selectedDistrict = selectedDistrictFilter,
                                        availableOnly = availableOnlyFilter,
                                        onBloodGroupChange = { viewModel.setBloodGroupFilter(it) },
                                        onDistrictChange = { viewModel.setDistrictFilter(it) },
                                        onAvailableOnlyChange = { viewModel.setAvailableOnlyFilter(it) },
                                        onRegisterClick = { viewModel.navigateTo(NavigationScreen.BECOME_DONOR) }
                                    )

                                    NavigationScreen.BECOME_DONOR -> DonorRegistrationScreen(
                                        language = language,
                                        onRegisterSubmit = { name, bg, phone, email, gender, age, district, upazila, lastDate, isAvailable, gps ->
                                            viewModel.registerDonor(name, bg, phone, email, gender, age, district, upazila, lastDate, isAvailable, gps)
                                        }
                                    )

                                    NavigationScreen.BLOOD_GROUPS -> BloodGroupsScreen(
                                        language = language
                                    )

                                    NavigationScreen.EVENTS -> EventsScreen(
                                        language = language,
                                        events = events,
                                        onToggleRegistration = { eventId, currentStatus ->
                                            viewModel.toggleEventRegistration(eventId, currentStatus)
                                        }
                                    )

                                    NavigationScreen.GALLERY -> GalleryScreen(
                                        language = language
                                    )

                                    NavigationScreen.SUCCESS_STORIES -> SuccessStoriesScreen(
                                        language = language,
                                        stories = stories
                                    )

                                    NavigationScreen.BLOG -> BlogScreen(
                                        language = language,
                                        blogs = blogs
                                    )

                                    NavigationScreen.VOLUNTEER -> VolunteerScreen(
                                        language = language,
                                        onSubmitVolunteer = { name, email, phone, district, occ, mot ->
                                            viewModel.submitVolunteerApp(name, email, phone, district, occ, mot)
                                        }
                                    )

                                    NavigationScreen.OUR_TEAM -> OurTeamScreen(
                                        language = language,
                                        team = InitialData.TEAM_MEMBERS
                                    )

                                    NavigationScreen.FAQ_CONTACT -> FaqContactScreen(
                                        language = language,
                                        faqs = InitialData.FAQ_ITEMS
                                    )

                                    NavigationScreen.DONOR_CARD -> DigitalDonorCardComponent(
                                        donor = userProfile,
                                        language = language,
                                        onDownloadClick = {
                                            Toast.makeText(
                                                this@MainActivity,
                                                if (language == AppLanguage.BANGLA) "ডিজিটাল ব্লাড ডোনার কার্ড ডাউনলোড সম্পূর্ণ হয়েছে!" else "Digital Donor Card saved to device gallery!",
                                                Toast.LENGTH_LONG
                                            ).show()
                                        }
                                    )

                                    NavigationScreen.ADMIN_DASHBOARD -> AdminVolunteerDashboardScreen(
                                        language = language,
                                        requests = bloodRequests,
                                        donors = donors,
                                        volunteerApps = volunteerApps,
                                        onUpdateRequestStatus = { reqId, status ->
                                            viewModel.updateRequestStatus(reqId, status)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
