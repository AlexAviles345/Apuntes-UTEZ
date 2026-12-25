package com.example.investigacioncontrolesandroid

import android.os.Bundle
import android.os.Handler
import androidx.appcompat.app.AppCompatActivity
import android.widget.ProgressBar
import androidx.activity.ComponentActivity
import com.example.investigacioncontrolesandroid.R

class ProgressBar : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_progress_bar)

        var progressStatus = 0
        var handler: Handler

        var progressBar: ProgressBar = findViewById(R.id.progressBar)
        handler = Handler(mainLooper)

        // Simulación de una tarea en segundo plano
        Thread {
            while (progressStatus < 100) {
                progressStatus += 1
                handler.post {
                    progressBar.progress = progressStatus
                }
                Thread.sleep(50)
            }
        }.start()
    }
}
