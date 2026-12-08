
package com.pubgboostai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Neon = Color(0xFF39FF70)
private val Dark = Color(0xFF080D0A)
private val Panel = Color(0xFF142019)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BoostApp()
        }
    }
}

@Composable
fun BoostApp() {
    val context = LocalContext.current

    val prefs = remember {
        context.getSharedPreferences(
            "boost_settings", 0
        )
    }

    var page by remember { mutableStateOf("Главная") }
    var weapon by remember { mutableStateOf("M416") }

    val scopes = listOf(
        "Без прицела", "Red Dot", "2x",
        "3x", "4x", "6x", "8x"
    )

    val values = remember {
        mutableStateListOf<Float>().apply {
            for (i in 0..6) {
                add(prefs.getFloat("gyro_$i", 200f))
            }
        }
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Neon,
            background = Dark,
            surface = Panel,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Dark)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                Text(
                    "PUBG BOOST AI",
                    color = Neon,
                    fontSize = 27.sp
                )

                Text(
                    "PRECISION EDITION • 7.0",
                    color = Color.LightGray,
                    fontSize = 12.sp
                )

                Spacer(Modifier.height(24.dp))

                when (page) {
                    "Главная" -> {
                        Text(
                            "ТВОЙ ИГРОВОЙ ПРОФИЛЬ",
                            color = Neon
                        )

                        Spacer(Modifier.height(12.dp))

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Panel
                            )
                        ) {
                            Column(
                                Modifier.padding(18.dp)
                            ) {
                                Text("Устройство: HONOR X9d")
                                Text("Управление: 4 пальца")
                                Text("Гироскоп: всегда включён")
                                Text("Оружие: $weapon")
                            }
                        }

                        Spacer(Modifier.height(20.dp))

                        Text(
                            "Добро пожаловать!",
                            color = Neon,
                            fontSize = 20.sp
                        )

                        Text(
                            "Настраивай чувствительность, " +
                            "сохраняй профили и улучшай " +
                            "результаты тренировок."
                        )
                    }

                    "Оружие" -> {
                        Text(
                            "ВЫБОР ОРУЖИЯ",
                            color = Neon,
                            fontSize = 20.sp
                        )

                        listOf(
                            "M416", "AKM", "SCAR-L",
                            "AUG", "UMP45", "DP-28"
                        ).forEach { gun ->
                            Button(
                                onClick = { weapon = gun },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Text(
                                    if (weapon == gun)
                                        "✓ $gun" else gun
                                )
                            }
                        }
                    }

                    "Настройки" -> {
                        Text(
                            "ЧУВСТВИТЕЛЬНОСТЬ ГИРОСКОПА",
                            color = Neon,
                            fontSize = 19.sp
                        )

                        scopes.forEachIndexed { i, scope ->
                            Spacer(Modifier.height(12.dp))

                            Text(
                                "$scope: ${values[i].toInt()}%"
                            )

                            Slider(
                                value = values[i],
                                onValueChange = {
                                    values[i] = it
                                },
                                valueRange = 0f..400f
                            )
                        }

                        Button(
                            onClick = {
                                values.forEachIndexed { i, value ->
                                    prefs.edit()
                                        .putFloat("gyro_$i", value)
                                        .apply()
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("СОХРАНИТЬ НАСТРОЙКИ")
                        }
                    }

                    "Профили" -> {
                        Text(
                            "МОИ ПРОФИЛИ",
                            color = Neon,
                            fontSize = 20.sp
                        )

                        Text("Текущая конфигурация: $weapon")

                        Button(
                            onClick = {
                                values.forEachIndexed { i, value ->
                                    prefs.edit()
                                        .putFloat("gyro_$i", value)
                                        .apply()
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("СОХРАНИТЬ ПРОФИЛЬ")
                        }
                    }
                }
            }

            NavigationBar(
                containerColor = Panel
            ) {
                listOf(
                    "Главная",
                    "Оружие",
                    "Настройки",
                    "Профили"
                ).forEach { item ->
                    NavigationBarItem(
                        selected = page == item,
                        onClick = { page = item },
                        icon = {},
                        label = {
                            Text(item, fontSize = 10.sp)
                        }
                    )
                }
            }
        }
    }
}
