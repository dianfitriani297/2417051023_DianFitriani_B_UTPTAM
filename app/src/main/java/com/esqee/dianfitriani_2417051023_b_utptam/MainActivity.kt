package com.esqee.dianfitriani_2417051023_b_utptam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.esqee.dianfitriani_2417051023_b_utptam.ui.theme.DianFitriani_2417051023_B_UTPTAMTheme

sealed class Screen {
    object Home : Screen()
    data class Detail(val anime: Anime) : Screen()
    data class Player(val anime: Anime) : Screen()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DianFitriani_2417051023_B_UTPTAMTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF0F1014)
                ) {
                    var currentScreen by remember {
                        mutableStateOf<Screen>(Screen.Home)
                    }

                    BackHandler(
                        enabled = currentScreen != Screen.Home
                    ) {
                        currentScreen = when (currentScreen) {
                            is Screen.Player -> {
                                Screen.Detail((currentScreen as Screen.Player).anime)
                            }
                            is Screen.Detail -> {
                                Screen.Home
                            }
                            else -> {
                                Screen.Home
                            }
                        }
                    }

                    when (val screen = currentScreen) {
                        is Screen.Home -> {
                            HomeScreen(
                                onAnimeClick = { anime ->
                                    currentScreen = Screen.Detail(anime)
                                }
                            )
                        }

                        is Screen.Detail -> {
                            DetailScreen(
                                anime = screen.anime,
                                onBack = {
                                    currentScreen = Screen.Home
                                },
                                onPlay = { anime ->
                                    currentScreen = Screen.Player(anime)
                                }
                            )
                        }

                        is Screen.Player -> {
                            PlayerScreen(
                                anime = screen.anime,
                                onBack = {
                                    currentScreen = Screen.Detail(screen.anime)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}