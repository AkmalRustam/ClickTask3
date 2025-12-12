package com.akmal.clicktask3.data.local.db.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.akmal.clicktask3.data.local.constant.LocalConstant.DATABASE_VERSION
import com.akmal.clicktask3.data.local.db.dao.TaskDao
import com.akmal.clicktask3.data.local.db.entity.TaskEntity

@Database(entities = [TaskEntity::class], version = DATABASE_VERSION, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}