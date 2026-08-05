package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "donors")
data class DonorEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val bloodGroup: String,
    val phone: String,
    val email: String = "",
    val gender: String = "Male",
    val age: Int = 25,
    val district: String,
    val upazila: String = "",
    val lastDonationDate: String = "Never",
    val isAvailable: Boolean = true,
    val totalDonations: Int = 1,
    val badge: String = "Hero Donor",
    val gpsCoordinates: String = ""
)

@Entity(tableName = "blood_requests")
data class BloodRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val patientName: String,
    val bloodGroup: String,
    val unitsNeeded: Int = 1,
    val hospital: String,
    val district: String,
    val upazila: String = "",
    val requiredDate: String,
    val contactNumber: String,
    val emergencyLevel: String, // CRITICAL, URGENT, NORMAL
    val status: String = "PENDING", // PENDING, MATCHED, COMPLETED
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // Blood Camp, Awareness, Volunteer Drive
    val location: String,
    val district: String,
    val date: String,
    val time: String,
    val description: String,
    val targetUnits: Int = 50,
    val isRegistered: Boolean = false
)

@Entity(tableName = "success_stories")
data class SuccessStoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val patientName: String,
    val bloodGroup: String,
    val hospital: String,
    val district: String,
    val storyContent: String,
    val date: String,
    val donorName: String
)

@Entity(tableName = "blog_posts")
data class BlogPostEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // Health Tips, Thalassemia, Awareness, Medical
    val summary: String,
    val fullContent: String,
    val author: String,
    val readTimeMinutes: Int = 3,
    val date: String
)

@Entity(tableName = "volunteer_applications")
data class VolunteerApplicationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val email: String,
    val phone: String,
    val district: String,
    val occupation: String,
    val motivation: String,
    val status: String = "SUBMITTED",
    val dateSubmitted: String = ""
)

data class TeamMember(
    val id: Int,
    val name: String,
    val role: String,
    val district: String,
    val phone: String,
    val email: String,
    val bio: String
)

data class LiveStats(
    val totalMembers: Int,
    val registeredDonors: Int,
    val requestsCompleted: Int,
    val livesSaved: Int,
    val activeVolunteers: Int,
    val bloodCampsOrganized: Int
)

data class FAQItem(
    val questionEn: String,
    val questionBn: String,
    val answerEn: String,
    val answerBn: String,
    val category: String
)

enum class AppLanguage {
    ENGLISH, BANGLA
}

enum class NavigationScreen(val route: String, val titleEn: String, val titleBn: String) {
    HOME("home", "Home", "হোম"),
    BLOOD_REQUEST("request", "Blood Request", "রক্তের আবেদন"),
    DONOR_DIRECTORY("donors", "Donor Directory", "ডোনার তালিকা"),
    BECOME_DONOR("register_donor", "Become Donor", "ডোনার হোন"),
    BLOOD_GROUPS("blood_groups", "Blood Groups", "রক্তের গ্রুপ"),
    EVENTS("events", "Events & Camps", "ইভেন্ট ও ক্যাম্প"),
    GALLERY("gallery", "Gallery", "গ্যালারি"),
    SUCCESS_STORIES("stories", "Success Stories", "সাফল্যের গল্প"),
    BLOG("blog", "Blog & Health Tips", "ব্লগ ও স্বাস্থ্য কথা"),
    VOLUNTEER("volunteer", "Volunteer", "স্বেচ্ছাসেবক"),
    OUR_TEAM("team", "Our Team", "আমাদের টিম"),
    FAQ_CONTACT("contact", "FAQ & Contact", "যোগাযোগ"),
    DONOR_CARD("donor_card", "Digital Donor Card", "ডিজিটাল ডোনার কার্ড"),
    ADMIN_DASHBOARD("admin", "Dashboard", "ড্যাশবোর্ড")
}
