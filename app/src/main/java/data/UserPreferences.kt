package data

import android.content.Context
import android.content.SharedPreferences

class UserPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveUsername(username: String) {
        prefs.edit().putString("username", username).apply()
    }

    fun getUsername(): String? {
        return prefs.getString("username", null)
    }

    fun savePassword(password: String) {
        prefs.edit().putString("password", password).apply()
    }

    fun getPassword(): String? {
        return prefs.getString("password", null)
    }


    fun clearPreferences() {
        prefs.edit().clear().apply()
    }
}