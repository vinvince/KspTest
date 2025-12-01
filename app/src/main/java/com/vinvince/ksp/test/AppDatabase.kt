package com.vinvince.ksp.test

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * @Description:
 *
 * @author: vinvince  @Date: 2025年12月01日 20:28
 */
@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}