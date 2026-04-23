package com.example.core.models

data class WorkoutDTO(
    val timerId: Int,
    val title: String?,
    val totalTime: Long,
    val intervals: List<IntervalDTO>,
)

data class IntervalDTO(
    val title: String,
    val time: Long,
)