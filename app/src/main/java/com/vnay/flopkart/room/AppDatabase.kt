package com.vnay.flopkart.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.vnay.flopkart.model.Product

@Database(
    entities = [Product::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase(){
    // define DAOs here to interact with the database
    abstract fun cartDao(): CartDao

    // Singleton database instance
    companion object{
        @Volatile // Ensures visibility of changes across threads
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context) : AppDatabase{
            // if INSTANCE is not null --> return it
            // if INSTANCE is null --> execute the code inside
            // the synchronized block to create the DB instance

            // synchronized: only one thread at a time
            // can enter this block
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cart_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}