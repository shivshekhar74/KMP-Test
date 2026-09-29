package com.example.myapplication.presentation.getstarted

data class SliderItem(
    val image: String,
    val title: String,
    val description: String = ""
)

data class GetStartedUiState(
    val currentPage: Int = 0,
    val sliderItems: List<SliderItem> = emptyList()
)