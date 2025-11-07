package com.example.descubremorelia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavGraph
import androidx.navigation.compose.rememberNavController
import com.example.descubremorelia.ui.theme.DescubremoreliaTheme
import com.example.descubremorelia.ui.theme.navigation.NavGraph
import com.example.descubremorelia.viewmodel.PlaceViewModel

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DescubremoreliaTheme {
                val navController = rememberNavController()
                val viewModel = remember { PlaceViewModel() }

                Surface(color = MaterialTheme.colorScheme.background) {
                    NavGraph(navController = navController, viewModel = viewModel)

                }
            }
        }
    }
}
