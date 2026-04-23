package com.example.network.models

import com.example.core.models.IntervalDTO
import com.example.core.models.WorkoutDTO
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class WorkoutResponseBody(

    @SerialName("timer")
    val timer: TimerResponseBody,

) {

    @Serializable
    class TimerResponseBody(

        @SerialName("timer_id")
        val timerId: Int,

        @SerialName("title")
        val title: String?,

        @SerialName("total_time")
        val totalTime: Long,

        @SerialName("intervals")
        val intervals: List<IntervalResponseBody>,

    )

    @Serializable
    class IntervalResponseBody(

        @SerialName("title")
        val title: String,

        @SerialName("time")
        val time: Long,

    )

}

fun  WorkoutResponseBody.toDTO() =
    timer.toDTO()

fun WorkoutResponseBody.TimerResponseBody.toDTO() =
    WorkoutDTO(
        timerId = timerId,
        title = title,
        totalTime = totalTime,
        intervals = intervals.map { it.toDTO() }
    )

fun WorkoutResponseBody.IntervalResponseBody.toDTO() =
    IntervalDTO(
        title = title,
        time = time
    )