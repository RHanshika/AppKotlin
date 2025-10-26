package com.example.moodify.data

// MemoryDataStore.kt
import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "moodify_prefs")

object MemoryDataStore {
    val MEMORIES = stringSetPreferencesKey("memories")
    val PIN = stringPreferencesKey("vault_pin")

    suspend fun saveMemory(context: Context, memory: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[MEMORIES] ?: emptySet()
            prefs[MEMORIES] = current + memory
        }
    }

    fun getMemories(context: Context): Flow<Set<String>> =
        context.dataStore.data.map { it[MEMORIES] ?: emptySet() }

    suspend fun savePin(context: Context, pin: String) {
        context.dataStore.edit { it[PIN] = pin }
    }

    fun getPin(context: Context): Flow<String?> =
        context.dataStore.data.map { it[PIN] }
}
