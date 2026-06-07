package com.sarikiz.ilauncher

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sarikiz.ilauncher.ui.theme.IlauncherTheme
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : ComponentActivity() {
    private val viewModel: LauncherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val theme by viewModel.theme.collectAsState()
            val language by viewModel.language.collectAsState()
            val isDark = when (theme) {
                "Dark" -> true
                "Light" -> false
                else -> isSystemInDarkTheme()
            }

            // Dil değişimi
            val locale = if (language == "tr") Locale("tr") else Locale("en")
            Locale.setDefault(locale)
            val configuration = Configuration(LocalConfiguration.current).apply {
                setLocale(locale)
            }
            val context = LocalContext.current.createConfigurationContext(configuration)

            CompositionLocalProvider(
                LocalContext provides context,
                LocalConfiguration provides configuration
            ) {
                IlauncherTheme(darkTheme = isDark) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        IlauncherApp(viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun IlauncherApp(viewModel: LauncherViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    
    var allApps by remember { mutableStateOf<List<AppInfo>>(emptyList()) }
    val favorites by viewModel.favorites.collectAsState()
    val alignment by viewModel.alignment.collectAsState()
    val language by viewModel.language.collectAsState()

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            allApps = AppManager.getInstalledApps(context)
        }
    }

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                favoritePackages = favorites,
                allApps = allApps,
                alignment = alignment,
                onAppClick = { packageName ->
                    AppManager.launchApp(context, packageName)
                },
                onRemoveFavorite = { pkg -> viewModel.removeFavorite(pkg) },
                onSwipeUp = { navController.navigate("appList") },
                onSwipeDown = { /* El feneri için eklenecek */ },
                onSwipeLeft = { navController.navigate("settings") },
                onSwipeRight = { /* Diğer işlemler */ }
            )
        }
        composable("appList") {
            AppListScreen(
                apps = allApps,
                favoritePackages = favorites,
                onAppClick = { packageName ->
                    AppManager.launchApp(context, packageName)
                },
                onAddFavorite = { pkg -> viewModel.addFavorite(pkg) },
                onRemoveFavorite = { pkg -> viewModel.removeFavorite(pkg) }
            )
        }
        composable("settings") {
            SettingsScreen(
                alignment = alignment,
                language = language,
                onNavigateToTheme = { navController.navigate("themeSettings") },
                onNavigateToSwipe = { navController.navigate("swipeSettings") },
                onFontSelected = { uri -> /* Font yükleme daha sonra eklenecek */ },
                onAlignmentChange = { align -> viewModel.setAlignment(align) },
                onLanguageChange = { lang -> viewModel.setLanguage(lang) }
            )
        }
        composable("themeSettings") {
            val currentTheme by viewModel.theme.collectAsState()
            ThemeSettingsScreen(
                currentTheme = currentTheme,
                onThemeChange = { theme -> viewModel.setTheme(theme) }
            )
        }
        composable("swipeSettings") {
            SwipeSettingsScreen()
        }
    }
}
