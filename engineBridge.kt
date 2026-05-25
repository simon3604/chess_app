package com.example.chessapp.engine

class ChessEngine {

    external fun sendCommand(cmd: String): String

    companion object {
        init {
            System.loadLibrary("chessengine")
        }
    }
}

