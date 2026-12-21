package com.vnay.flopkart.di

import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


// This object sets up a hilt module that can provide Firebase services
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
}