package com.real.cicdpractice

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel = viewModel()
) {

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column{
            Text(
                text = mainViewModel.randomNum.value.toString(),
                fontSize = 20.sp
            )

            Text(
                text = "Hardcoded text to check lint",
                fontSize = 20.sp
            )

            Image(
                painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = null
            )

            Button(
                onClick = { mainViewModel.generateRandomNum() }
            ) {
                Text(text = "GENERATE")
            }

        }

    }

}