package com.example.myapplication.presentation.getstarted



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size

import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import myapplication.shared.generated.resources.Res
import myapplication.shared.generated.resources.dvita_logo
import myapplication.shared.generated.resources.slider_img
import myapplication.shared.generated.resources.slider_img2
import myapplication.shared.generated.resources.start_slider2
import org.jetbrains.compose.resources.painterResource


@Composable
fun GetStartedScreen(
    viewModel: GetStartedViewModel,
    onGetStartedClick: () -> Unit
) {

    val uiState by viewModel.uiState.collectAsState()

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = {
            uiState.sliderItems.size
        }
    )

    LaunchedEffect(pagerState.currentPage) {
        viewModel.onPageChanged(pagerState.currentPage)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Logo
        Image(
            painter = painterResource(Res.drawable.dvita_logo),
            contentDescription = "Dvita Logo",
            modifier = Modifier
                .padding(top = 30.dp)
                .size(
                    width = 158.dp,
                    height = 59.dp
                ),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Slider
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { page ->

            SliderPage(
                item = uiState.sliderItems[page]
            )
        }

        // Indicators
        SliderIndicators(
            count = uiState.sliderItems.size,
            currentPage = uiState.currentPage
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Get Started
        GetStartedButton(
            onClick = onGetStartedClick
        )
    }


}

@Composable
private fun SliderPage(
    item: SliderItem
) {

    val imageResource = when (item.image) {
        "slider_img" -> Res.drawable.slider_img
        "slider_img2" -> Res.drawable.slider_img2
        "start_slider2" -> Res.drawable.start_slider2
        else -> Res.drawable.slider_img
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(imageResource),
            contentDescription = item.title,
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.75f),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = item.title,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}

@Composable
private fun SliderIndicators(
    count: Int,
    currentPage: Int
) {

    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {

        repeat(count) { index ->

            Box(
                modifier = Modifier
                    .padding(horizontal = 5.dp)
                    .size(
                        if (index == currentPage) 10.dp else 8.dp
                    )
                    .background(
                        color = if (index == currentPage) {
                            Color.Black
                        } else {
                            Color.LightGray
                        }
                    )
            )
        }
    }
}
@Composable
private fun GetStartedButton(
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .background(
                color = Color(0xFF000000)
            )
            .clickable {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "Get started",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}