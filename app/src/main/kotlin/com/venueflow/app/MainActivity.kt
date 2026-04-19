package com.venueflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.venueflow.core.ui.theme.VenueFlowTheme
import com.venueflow.feature.attendee.ui.dashboard.AttendeeDashboardScreen
import dagger.hilt.android.AndroidEntryPoint
import androidx.hilt.navigation.compose.hiltViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VenueFlowTheme {
                val navController = rememberNavController()
                
                NavHost(navController = navController, startDestination = "dashboard") {
                    composable("dashboard") {
                        AttendeeDashboardScreen(viewModel = hiltViewModel())
                    }
                    composable("help") {
                        // HelpScreen would be called here
                        Text("Help Screen")
                    }
                    // Additional feature routes for Staff, Vendor, Admin would go here
                }
            }
        }
    }
}
