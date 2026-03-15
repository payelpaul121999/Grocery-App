package com.egrocery.app

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.egrocery.app.ui.navigation.AppNavGraph
import com.egrocery.app.ui.theme.GroceryAppTheme
import com.egrocery.app.ui.theme.White
import com.egrocery.app.viewmodel.CartViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.compose.KoinAndroidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.core.context.startKoin
import org.koin.dsl.module

val appModule = module {
    viewModel { CartViewModel() }
}

class GroceryApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@GroceryApp)
            modules(appModule)
        }
    }
}

class MainActivity : ComponentActivity() {
    @OptIn(KoinExperimentalAPI::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GroceryAppTheme {
                KoinAndroidContext {
                    Surface(Modifier.fillMaxSize(), color = White) {
                        AppNavGraph(rememberNavController())
                    }
                }
            }
        }
    }
}
