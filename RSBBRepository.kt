package com.example.data.repository

import com.example.data.local.InitialData
import com.example.data.local.RSBBDataDao
import com.example.data.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class RSBBRepository(private val dao: RSBBDataDao) {

    val allDonors: Flow<List<DonorEntity>> = dao.getAllDonors()
    val allBloodRequests: Flow<List<BloodRequestEntity>> = dao.getAllBloodRequests()
    val allEvents: Flow<List<EventEntity>> = dao.getAllEvents()
    val allSuccessStories: Flow<List<SuccessStoryEntity>> = dao.getAllSuccessStories()
    val allBlogPosts: Flow<List<BlogPostEntity>> = dao.getAllBlogPosts()
    val allVolunteerApps: Flow<List<VolunteerApplicationEntity>> = dao.getAllVolunteerApplications()

    suspend fun seedInitialDataIfNeeded() {
        withContext(Dispatchers.IO) {
            val existingDonors = dao.getAllDonors().first()
            if (existingDonors.isEmpty()) {
                InitialData.INITIAL_DONORS.forEach { dao.insertDonor(it) }
                InitialData.INITIAL_REQUESTS.forEach { dao.insertBloodRequest(it) }
                InitialData.INITIAL_EVENTS.forEach { dao.insertEvent(it) }
                InitialData.INITIAL_STORIES.forEach { dao.insertSuccessStory(it) }
                InitialData.INITIAL_BLOGS.forEach { dao.insertBlogPost(it) }
            }
        }
    }

    suspend fun addDonor(donor: DonorEntity) = withContext(Dispatchers.IO) {
        dao.insertDonor(donor)
    }

    suspend fun addBloodRequest(request: BloodRequestEntity) = withContext(Dispatchers.IO) {
        dao.insertBloodRequest(request)
    }

    suspend fun updateRequestStatus(requestId: Int, newStatus: String) = withContext(Dispatchers.IO) {
        dao.updateRequestStatus(requestId, newStatus)
    }

    suspend fun toggleEventRegistration(eventId: Int, currentStatus: Boolean) = withContext(Dispatchers.IO) {
        dao.updateEventRegistration(eventId, !currentStatus)
    }

    suspend fun addVolunteerApp(app: VolunteerApplicationEntity) = withContext(Dispatchers.IO) {
        dao.insertVolunteerApplication(app)
    }

    fun getDonorsByBloodGroup(bloodGroup: String): Flow<List<DonorEntity>> {
        return dao.getDonorsByBloodGroup(bloodGroup)
    }

    fun getDonorsByDistrict(district: String): Flow<List<DonorEntity>> {
        return dao.getDonorsByDistrict(district)
    }
}
