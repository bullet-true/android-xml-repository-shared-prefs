package com.example.repositoryapp

import android.content.Context
import android.content.SharedPreferences
import android.widget.Toast

const val PREFERENCE_NAME = "prefer_name"
const val SHARED_PREFS_KEY = "shared_prefs_key"


class Repository(private val context: Context) {
    private var localVal: String? = null
    private lateinit var prefs: SharedPreferences

    private fun getDataFromSharedPreference(): String? {
        val prefs = context.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
        return prefs.getString(SHARED_PREFS_KEY, null)
    }

    private fun getDataFromLocalVariable(): String? = localVal

    fun saveText(inputText: String?) {
        // чтобы при запуске значение text было равно null и сработала ветка else в getText()
        val text = inputText.takeIf { !it.isNullOrEmpty() }

        prefs = context.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
        val editor: SharedPreferences.Editor = prefs.edit().putString(SHARED_PREFS_KEY, text)
        editor.apply()

        localVal = text

        showToast(
            "SAVED: local val = $localVal, prefs = ${
                prefs.getString(
                    SHARED_PREFS_KEY,
                    null
                )
            }"
        )
    }

    fun clearText() {
        prefs = context.getSharedPreferences(PREFERENCE_NAME, Context.MODE_PRIVATE)
        prefs.edit().clear().apply()
        localVal = null

        showToast(
            "CLEARED: local val = $localVal, prefs = ${
                prefs.getStringSet(
                    SHARED_PREFS_KEY,
                    null
                )
            }"
        )
    }

    fun getText(): String {
        return when {
            getDataFromLocalVariable() != null -> getDataFromLocalVariable()!!
            getDataFromSharedPreference() != null -> getDataFromSharedPreference()!!
            else -> "There is no single source that contains any string"
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
}