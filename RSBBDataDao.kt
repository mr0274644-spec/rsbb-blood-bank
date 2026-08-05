package com.example.data.local

import androidx.room.*
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RSBBDataDao {
    // Donors
    @Query("SELECT * FROM donors ORDER BY id DESC")
    fun getAllDonors(): Flow<List<DonorEntity>>

    @Query("SELECT * FROM donors WHERE bloodGroup = :bloodGroup ORDER BY isAvailable DESC")
    fun getDonorsByBloodGroup(bloodGroup: String): Flow<List<DonorEntity>>

    @Query("SELECT * FROM donors WHERE district LIKE '%' || :district || '%' ORDER BY isAvailable DESC")
    fun getDonorsByDistrict(district: String): Flow<List<DonorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDonor(donor: DonorEntity)

    @Update
    suspend fun updateDonor(donor: DonorEntity)

    // Blood Requests
    @Query("SELECT * FROM blood_requests ORDER BY createdAt DESC")
    fun getAllBloodRequests(): Flow<List<BloodRequestEntity>>

    @Query("SELECT * FROM blood_requests WHERE emergencyLevel = :level ORDER BY createdAt DESC")
    fun getBloodRequestsByEmergency(level: String): Flow<List<BloodRequestEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBloodRequest(request: BloodRequestEntity)

    @Query("UPDATE blood_requests SET status = :status WHERE id = :requestId")
    suspend fun updateRequestStatus(requestId: Int, status: String)

    // Events
    @Query("SELECT * FROM events ORDER BY id DESC")
    fun getAllEvents(): Flow<List<EventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: EventEntity)

    @Query("UPDATE events SET isRegistered = :isRegistered WHERE id = :eventId")
    suspend fun updateEventRegistration(eventId: Int, isRegistered: Boolean)

    // Success Stories
    @Query("SELECT * FROM success_stories ORDER BY id DESC")
    fun getAllSuccessStories(): Flow<List<SuccessStoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSuccessStory(story: SuccessStoryEntity)

    // Blog Posts
    @Query("SELECT * FROM blog_posts ORDER BY id DESC")
    fun getAllBlogPosts(): Flow<List<BlogPostEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBlogPost(post: BlogPostEntity)

    // Volunteer Applications
    @Query("SELECT * FROM volunteer_applications ORDER BY id DESC")
    fun getAllVolunteerApplications(): Flow<List<VolunteerApplicationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVolunteerApplication(app: VolunteerApplicationEntity)
}
