package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [VipGuest::class, RoomOrder::class, AcademicCourse::class],
    version = 2,
    exportSchema = false
)
abstract class ZafirDatabase : RoomDatabase() {
    abstract fun zafirDao(): ZafirDao

    companion object {
        @Volatile
        private var INSTANCE: ZafirDatabase? = null

        fun getDatabase(context: Context): ZafirDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ZafirDatabase::class.java,
                    "zafir_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
