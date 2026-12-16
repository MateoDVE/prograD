package com.calyrsoft.ucbp1.features.clock

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.material3.Text
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ClockViewModel(private val repository: ClockRepository) : ViewModel() {
    private val _time = MutableStateFlow(repository.getTime())
    val time = _time.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                delay(1000)
                _time.value = repository.getTime()
            }
        }
    }
}

interface ClockRepository {
    fun getTime(): Long
}

class ClockRepositoryImpl(private val dataSource: ClockDataSource) : ClockRepository {
    override fun getTime(): Long {
        return dataSource.getTime()
    }
}

interface ClockDataSource {
    fun getTime(): Long
}

class ClockDataSourceImpl : ClockDataSource {
    override fun getTime(): Long {
        // Simulate a network call
        return System.currentTimeMillis()
    }
}

@Composable
fun Clock(viewModel: ClockViewModel) {
    val time by viewModel.time.collectAsState()
    val sdf = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    Text(text = sdf.format(Date(time)))
}
