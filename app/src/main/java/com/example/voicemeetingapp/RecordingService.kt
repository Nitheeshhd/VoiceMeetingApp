package com.example.voicemeetingapp

import android.app.Service
import android.content.Intent
import android.media.MediaRecorder
import android.os.IBinder
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import kotlinx.coroutines.*
import java.io.File

class RecordingService : Service() {

    private var recorder: MediaRecorder? = null
    private var chunkIndex = 0
    private var recordingJob: Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        startChunkRecording()

        return START_NOT_STICKY
    }

    private fun startChunkRecording() {

        recordingJob = CoroutineScope(Dispatchers.IO).launch {

            while (true) {

                chunkIndex++

                val file = File(
                    getExternalFilesDir(null),
                    "chunk_$chunkIndex.mp3"
                )

                recorder = MediaRecorder().apply {
                    setAudioSource(MediaRecorder.AudioSource.MIC)
                    setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                    setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                    setOutputFile(file.absolutePath)
                    prepare()
                    start()
                }

                delay(30000)   // record for 30 seconds

                try {
                    recorder?.stop()
                } catch (e: Exception) {
                    e.printStackTrace()
                }

                recorder?.release()
                recorder = null

                // Start Transcription Worker
                val request = OneTimeWorkRequestBuilder<TranscriptionWorker>()
                    .build()

                WorkManager.getInstance(applicationContext)
                    .enqueue(request)
            }
        }
    }

    override fun onDestroy() {

        recordingJob?.cancel()

        try {
            recorder?.stop()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        recorder?.release()
        recorder = null

        super.onDestroy()
    }
}