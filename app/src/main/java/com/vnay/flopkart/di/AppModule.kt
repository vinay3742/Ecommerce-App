package com.vnay.flopkart.di

import android.content.Context
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.vnay.flopkart.repositories.CartRepository
import com.vnay.flopkart.room.AppDatabase
import com.vnay.flopkart.room.CartDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


// This object sets up a hilt module that can provide Room & Firebase services
// throughout your app as singleton instances, making DI easy & centralized
@Module // define how to provide certain dependencies
@InstallIn(SingletonComponent::class) // dependencies are available app-wide
object AppModule {
    // Provides Firebase Firestore instance
    @Provides
    @Singleton
    fun provideFirebaseFirestore(): FirebaseFirestore{
        return FirebaseFirestore.getInstance()
    }

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext appContext : Context): AppDatabase{
        return AppDatabase.getDatabase(appContext)
    }

    @Provides
    fun provideCartDao(appDatabase: AppDatabase): CartDao{
        return appDatabase.cartDao()
    }

    @Provides
    fun provideCartRepository(cartDao: CartDao): CartRepository{
        return CartRepository(cartDao)
    }

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = Firebase.auth
}