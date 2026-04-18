package com.example.homework.domain.scheduler

interface ClassAlarmScheduler {
    fun schedule(time: String, userName: String)
    fun cancel()
}
