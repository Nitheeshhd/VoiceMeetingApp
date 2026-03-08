package com.example.voicemeetingapp

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class TranscriptionWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {

        val fakeTranscript =
            "This is a mock transcription of the recorded meeting."

        println(fakeTranscript)

        return Result.success()
    }
}