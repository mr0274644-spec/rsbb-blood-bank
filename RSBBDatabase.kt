package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.*

@Database(
    entities = [
        DonorEntity::class,
        BloodRequestEntity::class,
        EventEntity::class,
        SuccessStoryEntity::class,
        BlogPostEntity::class,
        VolunteerApplicationEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class RSBBDatabase : RoomDatabase() {
    abstract fun rsbbDao(): RSBBDataDao

    companion object {
        @Volatile
        private var INSTANCE: RSBBDatabase? = null

        fun getDatabase(context: Context): RSBBDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RSBBDatabase::class.java,
                    "rsbb_blood_bank_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
