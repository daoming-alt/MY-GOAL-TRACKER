package com.goaltracker.android.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.goaltracker.android.data.local.dao.GoalEntityDao
import com.goaltracker.android.data.local.util.Converters
import com.goaltracker.android.domain.model.GoalEntity

@Database(
    version = 1, exportSchema = false, entities = [GoalEntity::class]
)
@TypeConverters(Converters::class)
abstract class AppDb : RoomDatabase() {

    abstract val goalEntityDao: GoalEntityDao

    companion object {

        private const val dbName = "goaltracker.db"

        @Volatile
        private var INSTANCE: AppDb? = null

        private fun buildDatabase(context: Context): AppDb {
            return Room.databaseBuilder(context = context, name = dbName, klass = AppDb::class.java)
                .fallbackToDestructiveMigration(true).build()

        }

        fun appDb(context: Context) = INSTANCE ?: synchronized(this) {
            INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
        }

    }
}