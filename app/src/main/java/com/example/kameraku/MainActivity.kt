package com.example.kameraku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.kameraku.ui.theme.KameraKuTheme
import data.local.TokenStorage
import remote.ApiClient
import repository.KameraKuRepository
import ui.KameraKuNavGraph
import viewmodel.AuthViewModel
import viewmodel.EquipmentViewModel
import viewmodel.RentalViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val tokenStorage = TokenStorage(applicationContext)
        val apiService = ApiClient.createService(tokenStorage)
        val repository = KameraKuRepository(apiService, tokenStorage)

        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return when {
                    modelClass.isAssignableFrom(AuthViewModel::class.java) ->
                        AuthViewModel(repository) as T
                    modelClass.isAssignableFrom(EquipmentViewModel::class.java) ->
                        EquipmentViewModel(repository) as T
                    modelClass.isAssignableFrom(RentalViewModel::class.java) ->
                        RentalViewModel(repository) as T
                    else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
                }
            }
        }

        val provider = ViewModelProvider(this, factory)
        val authViewModel = provider[AuthViewModel::class.java]
        val equipmentViewModel = provider[EquipmentViewModel::class.java]
        val rentalViewModel = provider[RentalViewModel::class.java]

        setContent {
            KameraKuTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    KameraKuNavGraph(
                        authViewModel = authViewModel,
                        equipmentViewModel = equipmentViewModel,
                        rentalViewModel = rentalViewModel
                    )
                }
            }
        }
    }
}
