package com.smartpark.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "smartpark_prefs")

data class UserSession(
    val token: String,
    val userId: Int,
    val phone: String,
    val fullName: String,
    val role: String
)

@Singleton
class TokenStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val ds = context.dataStore

    val tokenFlow: Flow<String?> = ds.data.map { prefs: Preferences -> prefs[KEY_TOKEN] }
    val sessionFlow: Flow<UserSession?> = ds.data.map { prefs ->
        val token = prefs[KEY_TOKEN] ?: return@map null
        val id = prefs[KEY_USER_ID] ?: return@map null
        val phone = prefs[KEY_PHONE] ?: return@map null
        val name = prefs[KEY_NAME] ?: ""
        val role = prefs[KEY_ROLE] ?: "client"
        UserSession(token, id, phone, name, role)
    }

    suspend fun currentToken(): String? = ds.data.first()[KEY_TOKEN]

    suspend fun save(session: UserSession) {
        ds.edit { prefs ->
            prefs[KEY_TOKEN] = session.token
            prefs[KEY_USER_ID] = session.userId
            prefs[KEY_PHONE] = session.phone
            prefs[KEY_NAME] = session.fullName
            prefs[KEY_ROLE] = session.role
        }
    }

    suspend fun clear() {
        ds.edit { prefs ->
            prefs.remove(KEY_TOKEN)
            prefs.remove(KEY_USER_ID)
            prefs.remove(KEY_PHONE)
            prefs.remove(KEY_NAME)
            prefs.remove(KEY_ROLE)
        }
    }

    private companion object {
        val KEY_TOKEN = stringPreferencesKey("auth_token")
        val KEY_USER_ID = intPreferencesKey("user_id")
        val KEY_PHONE = stringPreferencesKey("user_phone")
        val KEY_NAME = stringPreferencesKey("user_name")
        val KEY_ROLE = stringPreferencesKey("user_role")
    }
}
