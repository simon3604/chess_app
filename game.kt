package com.example.chessapp

val engine = ChessEngine()

engine.init()

engine.setPosition(
    "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1"
)

val bestMove = engine.search(10)

println(bestMove)