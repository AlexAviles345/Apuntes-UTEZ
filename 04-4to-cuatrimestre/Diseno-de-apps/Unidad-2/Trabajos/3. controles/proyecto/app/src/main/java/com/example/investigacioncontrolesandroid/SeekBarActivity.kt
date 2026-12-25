package com.example.investigacioncontrolesandroid

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.view.ViewCompat
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.widget.SeekBar
import com.example.investigacioncontrolesandroid.R

class SeekBarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seek_bar)

        val seekBar = findViewById<SeekBar>(R.id.seekbar)

        val min = 20
        val max = 80

        // Ajustar el valor máximo del SeekBar
        seekBar.max = max - min

        // Modificar las propiedades del SeekBar
        seekBar.progress = 50

    }
}
