package com.example.chessapp

enum class Piece {
    WP,
    WN,
    WB,
    WR,
    WQ,
    WK,
    BP,
    BN,
    BB,
    BR,
    BQ,
    BK
}

enum class CastlingRights(val value: Int) {
    CWK(1),
    CWQ(2),
    CBK(4),
    CBQ(8)
}

class Board {
  val pieces = ULongArray(12)

  var whiteToMove: Boolean = true

  var castlingRights: UByte = 0uL
  
  var halfMoveClock: Int = 0
  var fullMoveNumber: Int = 1

}