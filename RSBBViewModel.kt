package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.RSBBDatabase
import com.example.data.model.*
import com.example.data.repository.RSBBRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class RSBBViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: RSBBRepository

    val allDonors: StateFlow<List<DonorEntity>>
    val allBloodRequests: StateFlow<List<BloodRequestEntity>>
    val allEvents: StateFlow<List<EventEntity>>
    val allSuccessStories: StateFlow<List<SuccessStoryEntity>>
    val allBlogPosts: StateFlow<List<BlogPostEntity>>
    val allVolunteerApps: StateFlow<List<VolunteerApplicationEntity>>

    // App Preferences
    private val _appLanguage = MutableStateFlow(AppLanguage.ENGLISH)
    val appLanguage: StateFlow<AppLanguage> = _appLanguage.asStateFlow()

    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val _currentScreen = MutableStateFlow(NavigationScreen.HOME)
    val currentScreen: StateFlow<NavigationScreen> = _currentScreen.asStateFlow()

    // Donor Filters
    private val _selectedBloodGroupFilter = MutableStateFlow<String?>(null)
    val selectedBloodGroupFilter: StateFlow<String?> = _selectedBloodGroupFilter.asStateFlow()

    private val _selectedDistrictFilter = MutableStateFlow<String?>(null)
    val selectedDistrictFilter: StateFlow<String?> = _selectedDistrictFilter.asStateFlow()

    private val _availableOnlyFilter = MutableStateFlow(false)
    val availableOnlyFilter: StateFlow<Boolean> = _availableOnlyFilter.asStateFlow()

    // Blood Request Filters
    private val _selectedRequestEmergencyFilter = MutableStateFlow<String?>(null)
    val selectedRequestEmergencyFilter: StateFlow<String?> = _selectedRequestEmergencyFilter.asStateFlow()

    // Message Toast / Dialog State
    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    // User Profile for Digital Card
    private val _userProfile = MutableStateFlow(
        DonorEntity(
            id = 999,
            name = "Sabbir Hossain",
            bloodGroup = "O+",
            phone = "+8801712345678",
            email = "sabbir.hossain@example.com",
            gender = "Male",
            age = 26,
            district = "Dhaka",
            upazila = "Mirpur",
            lastDonationDate = "2026-05-15",
            isAvailable = true,
            totalDonations = 7,
            badge = "Gold Volunteer Hero",
            gpsCoordinates = "23.8103° N, 90.4125° E"
        )
    )
    val userProfile: StateFlow<DonorEntity> = _userProfile.asStateFlow()

    init {
        val database = RSBBDatabase.getDatabase(application)
        repository = RSBBRepository(database.rsbbDao())

        viewModelScope.launch {
            repository.seedInitialDataIfNeeded()
        }

        allDonors = repository.allDonors.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
        allBloodRequests = repository.allBloodRequests.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
        allEvents = repository.allEvents.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
        allSuccessStories = repository.allSuccessStories.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
        allBlogPosts = repository.allBlogPosts.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
        allVolunteerApps = repository.allVolunteerApps.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
        )
    }

    fun toggleLanguage() {
        _appLanguage.value = if (_appLanguage.value == AppLanguage.ENGLISH) AppLanguage.BANGLA else AppLanguage.ENGLISH
    }

    fun toggleTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun navigateTo(screen: NavigationScreen) {
        _currentScreen.value = screen
    }

    fun setBloodGroupFilter(group: String?) {
        _selectedBloodGroupFilter.value = group
    }

    fun setDistrictFilter(district: String?) {
        _selectedDistrictFilter.value = district
    }

    fun setAvailableOnlyFilter(availableOnly: Boolean) {
        _availableOnlyFilter.value = availableOnly
    }

    fun setRequestEmergencyFilter(level: String?) {
        _selectedRequestEmergencyFilter.value = level
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun submitBloodRequest(
        patientName: String,
        bloodGroup: String,
        units: Int,
        hospital: String,
        district: String,
        upazila: String,
        requiredDate: String,
        contactNumber: String,
        emergencyLevel: String,
        notes: String
    ) {
        viewModelScope.launch {
            val newRequest = BloodRequestEntity(
                patientName = patientName,
                bloodGroup = bloodGroup,
                unitsNeeded = units,
                hospital = hospital,
                district = district,
                upazila = upazila,
                requiredDate = requiredDate,
                contactNumber = contactNumber,
                emergencyLevel = emergencyLevel,
                status = "PENDING",
                notes = notes
            )
            repository.addBloodRequest(newRequest)
            _snackbarMessage.value = if (_appLanguage.value == AppLanguage.BANGLA)
                "জরুরি রক্তের আবেদন সফলভাবে জমা দেওয়া হয়েছে!"
            else "Emergency blood request submitted successfully!"
            _currentScreen.value = NavigationScreen.BLOOD_REQUEST
        }
    }

    fun registerDonor(
        name: String,
        bloodGroup: String,
        phone: String,
        email: String,
        gender: String,
        age: Int,
        district: String,
        upazila: String,
        lastDonationDate: String,
        isAvailable: Boolean,
        gpsCoordinates: String
    ) {
        viewModelScope.launch {
            val newDonor = DonorEntity(
                name = name,
                bloodGroup = bloodGroup,
                phone = phone,
                email = email,
                gender = gender,
                age = age,
                district = district,
                upazila = upazila,
                lastDonationDate = lastDonationDate,
                isAvailable = isAvailable,
                totalDonations = 1,
                badge = "Newly Registered Hero",
                gpsCoordinates = gpsCoordinates
            )
            repository.addDonor(newDonor)
            _userProfile.value = newDonor
            _snackbarMessage.value = if (_appLanguage.value == AppLanguage.BANGLA)
                "রক্তদাতা হিসেবে আপনার নিবন্ধন সম্পন্ন হয়েছে!"
            else "Donor registration completed successfully!"
            _currentScreen.value = NavigationScreen.DONOR_DIRECTORY
        }
    }

    fun submitVolunteerApp(
        fullName: String,
        email: String,
        phone: String,
        district: String,
        occupation: String,
        motivation: String
    ) {
        viewModelScope.launch {
            val newApp = VolunteerApplicationEntity(
                fullName = fullName,
                email = email,
                phone = phone,
                district = district,
                occupation = occupation,
                motivation = motivation,
                status = "SUBMITTED",
                dateSubmitted = "Today"
            )
            repository.addVolunteerApp(newApp)
            _snackbarMessage.value = if (_appLanguage.value == AppLanguage.BANGLA)
                "স্বেচ্ছাসেবক আবেদনপত্র জমা হয়েছে! আরএসবিবি টিম শীঘ্রই যোগাযোগ করবে।"
            else "Volunteer application submitted! RSBB team will contact you soon."
        }
    }

    fun updateRequestStatus(requestId: Int, newStatus: String) {
        viewModelScope.launch {
            repository.updateRequestStatus(requestId, newStatus)
            _snackbarMessage.value = "Request status updated to $newStatus"
        }
    }

    fun toggleEventRegistration(eventId: Int, currentStatus: Boolean) {
        viewModelScope.launch {
            repository.toggleEventRegistration(eventId, currentStatus)
            _snackbarMessage.value = if (!currentStatus)
                "Registered for event successfully!"
            else "Event registration cancelled."
        }
    }
}
