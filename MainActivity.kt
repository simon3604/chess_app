package com.example.chessapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var board: ChessBoard

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load the UI layout
        setContentView(R.layout.activity_main)

        // Setup code here
        // Examples:
        // setupBoard()
        // setupButtons()

        println("onCreate called")
    }

    override fun onStart() {
        super.onStart()

        Thread {

            while (true) {

                val msg = bluetoothManager.read()

                if (msg != null) {

                    println(msg)

                }
            }

        }.start()

        // Activity is now visible

        println("onStart called")
    }

    override fun onStop() {
        super.onStop()

        bluetoothManager.disconnect()
    }


    
}