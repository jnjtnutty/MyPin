package com.example.mypin.presentation.map

import com.example.mypin.domain.model.PinEntity
import com.example.mypin.domain.repository.PinRepository
import com.example.mypin.domain.usecase.GetPinsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MapViewModelTest {

    private val museum = PinEntity("museum", "SFMOMA", "Art", 37.7857, -122.4011, "", 4.7, 0.4)
    private val bakery = PinEntity("bakery", "Tartine", "Food", 37.7614, -122.4241, "", 4.9, 0.5)

    @Before
    fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun tearDown() = Dispatchers.resetMain()

    private fun viewModelFor(result: Result<List<PinEntity>>) =
        MapViewModel(GetPinsUseCase(object : PinRepository {
            override suspend fun getPins() = result
        }))

    private fun MapViewModel.success() = uiState.value as MapUiState.Success

    @Test
    fun `all places are shown as soon as they load`() {
        val viewModel = viewModelFor(Result.success(listOf(museum, bakery)))

        assertEquals(listOf(museum, bakery), viewModel.success().filteredPins)
    }

    @Test
    fun `a failed load is reported`() {
        val viewModel = viewModelFor(Result.failure(IllegalStateException("offline")))

        assertEquals("offline", (viewModel.uiState.value as MapUiState.Error).message)
    }

    @Test
    fun `a filter narrows the places but keeps the full list for colours`() {
        val viewModel = viewModelFor(Result.success(listOf(museum, bakery)))

        viewModel.filterByCategory("Food")

        assertEquals(listOf(bakery), viewModel.success().filteredPins)
        assertEquals(listOf(museum, bakery), viewModel.success().pins)
    }

    @Test
    fun `changing the filter clears the selected place`() {
        val viewModel = viewModelFor(Result.success(listOf(museum, bakery)))
        viewModel.selectPin(museum.id)

        viewModel.filterByCategory("Food")

        assertNull(viewModel.success().selectedPinId)
    }
}
