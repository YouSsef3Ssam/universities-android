package com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dge.universities.task.core.common.events.UniversityEvent
import com.dge.universities.task.core.common.events.UniversityEventStream
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class UniversityDetailsViewModel
    @Inject
    constructor(
        private val eventStream: UniversityEventStream,
    ) : ViewModel() {
        private val _actions: MutableSharedFlow<UniversityDetailsActions> = MutableSharedFlow()
        val actions: SharedFlow<UniversityDetailsActions> = _actions.asSharedFlow()

        fun onEvent(event: UniversityDetailsEvents) {
            when (event) {
                UniversityDetailsEvents.RefreshButtonClicked -> {
                    fireRefreshEvent()
                    closeScreen()
                }

                UniversityDetailsEvents.BackButtonClicked -> {
                    closeScreen()
                }

                UniversityDetailsEvents.MissingUniversityData -> {
                    closeScreen()
                }
            }
        }

        private fun fireRefreshEvent() {
            viewModelScope.launch {
                eventStream.fire(event = UniversityEvent.RefreshUniversities)
            }
        }

        private fun closeScreen() {
            viewModelScope.launch {
                _actions.emit(UniversityDetailsActions.CloseScreen)
            }
        }
    }
