package com.example.myapplication.presentation.getstarted
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GetStartedViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        GetStartedUiState(
            sliderItems = listOf(
                SliderItem(
                    image = "slider_img",
                    title = "See It. Try It. Love It. — Eye wear, Reimagined."
                ),
                SliderItem(
                    image = "slider_img2",
                    title = "Perfect Frames. Virtual Fit. Real Confidence."
                ),
                SliderItem(
                    image = "start_slider2",
                    title = "Try Before You Buy — In Just a Blink!"
                )
            )
        )
    )

    val uiState: StateFlow<GetStartedUiState> = _uiState.asStateFlow()

    fun onPageChanged(page: Int) {
        _uiState.value = _uiState.value.copy(
            currentPage = page
        )
    }
}