package com.dge.universities.task.core.common.events

sealed interface UniversityEvent {
    data object RefreshUniversities : UniversityEvent
}
