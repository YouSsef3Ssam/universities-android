package com.dge.universities.task.core.common.events

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UniversityEventStream
    @Inject
    constructor() {
        private val _events = MutableSharedFlow<UniversityEvent>(extraBufferCapacity = 1)
        val events = _events.asSharedFlow()

        suspend fun fire(event: UniversityEvent) {
            _events.emit(event)
        }
    }
