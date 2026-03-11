package com.sophia.sortinghat.ui.screens

import androidx.compose.animation.expandHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sophia.sortinghat.R
import com.sophia.sortinghat.model.House
import com.sophia.sortinghat.ui.components.HogwartsHeader
import com.sophia.sortinghat.ui.components.HogwartsLogo
import com.sophia.sortinghat.ui.components.HouseArea
import com.sophia.sortinghat.ui.components.SortingButton
import com.sophia.sortinghat.ui.components.SortingState
import com.sophia.sortinghat.ui.theme.SortingHatTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SortingHatScreen() {

    val houses = listOf(
        House("Grifinória", R.drawable.gryffindor_1, Color.Red),
        House("Sonserina", R.drawable.slytherin_1, Color.Green),
        House("Corvinal", R.drawable.ravenclaw_1, Color.Blue),
        House("Lufa-Lufa", R.drawable.hufflepuff_1, Color.Yellow)
    )

    var selectedHouse by remember { mutableStateOf<House?>(null) }
    var state by remember { mutableStateOf<SortingState>(SortingState.IDLE) }
    val scope = rememberCoroutineScope()

    suspend fun sortHouse(){
        if(state !== SortingState.IDLE) return

        state = SortingState.SORTING
        selectedHouse = null

        delay(3000)

        selectedHouse = houses.random()
        state = SortingState.RESULT

        delay(3000)

        selectedHouse = null
        state = SortingState.IDLE
    }
    Scaffold(
        containerColor = Color(0xFF0c0c1e)
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HogwartsHeader()
            Box(
                modifier = Modifier
                    .weight(1f)//estica o box
                    .fillMaxWidth()
            ) {
                HouseArea(
                    house = selectedHouse,
                    state = state
                )
            }

            SortingButton(state = state){
                scope.launch{
                    sortHouse()
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }

    }
}

@Preview
@Composable
private fun SortingHatScreenPreview() {
    SortingHatTheme {
        SortingHatScreen()
    }
}