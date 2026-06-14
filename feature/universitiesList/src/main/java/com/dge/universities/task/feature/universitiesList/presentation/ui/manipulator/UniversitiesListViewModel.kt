package com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dge.universities.task.core.common.events.UniversityEvent
import com.dge.universities.task.core.common.events.UniversityEventStream
import com.dge.universities.task.feature.universitiesList.domain.usecase.GetLocalUniversitiesUseCase
import com.dge.universities.task.feature.universitiesList.domain.usecase.RefreshUniversitiesUseCase
import com.dge.universities.task.feature.universitiesList.presentation.mapper.toArgs
import com.dge.universities.task.feature.universitiesList.presentation.mapper.toUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class UniversitiesListViewModel
    @Inject
    constructor(
        private val getLocalUniversitiesUseCase: GetLocalUniversitiesUseCase,
        private val refreshUniversitiesUseCase: RefreshUniversitiesUseCase,
        private val eventStream: UniversityEventStream,
    ) : ViewModel() {
        private val _state: MutableStateFlow<UniversitiesListState> = MutableStateFlow(UniversitiesListState())
        val state: StateFlow<UniversitiesListState> = _state.asStateFlow()

        private val _actions = MutableSharedFlow<UniversitiesListNavigationActionCallbacks>()
        val actions: SharedFlow<UniversitiesListNavigationActionCallbacks> = _actions.asSharedFlow()

        init {
            observeLocalUniversities()
            refreshUniversities(showLoading = true)
            observeEvents()
        }

        fun onEvent(event: UniversitiesListEvents) {
            when (event) {
                is UniversitiesListEvents.UniversityItemClicked -> {
                    viewModelScope.launch {
                        _actions.emit(
                            UniversitiesListNavigationActionCallbacks.NavigateToDetails(
                                university = event.university.toArgs(),
                            ),
                        )
                    }
                }

                UniversitiesListEvents.RetryButtonClicked -> {
                    refreshUniversities(showLoading = true)
                }
            }
        }

        private fun observeLocalUniversities() {
            getLocalUniversitiesUseCase()
                .map { universities -> universities.map { it.toUI() } }
                .onEach { universities ->
                    _state.update { it.copy(universities = universities) }
                }
                .launchIn(viewModelScope)
        }

        private fun refreshUniversities(showLoading: Boolean) {
            viewModelScope.launch {
                _state.update { it.copy(isLoading = showLoading) }
                try {
                    refreshUniversitiesUseCase()
                    _state.update { it.copy(isLoading = false) }
                } catch (e: Exception) {
                    _state.update { it.copy(isLoading = false, error = e) }
                }
            }
        }

        private fun observeEvents() {
            viewModelScope.launch {
                eventStream.events.collect { event ->
                    when (event) {
                        UniversityEvent.RefreshUniversities -> {
                            refreshUniversities(showLoading = false)
                        }
                    }
                }
            }
        }
    }
