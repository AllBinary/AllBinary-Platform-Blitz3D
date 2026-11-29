; jpackage org.allbinary.game.score
; jinterface HighScoresInterface
; jabstract HighScoresInterface getList_0
; jabstract HighScoresInterface addHighScore_1
; jabstract HighScoresInterface getTotal_0
; jabstract HighScoresInterface isBestScore_1
Global HighScoresInterface__sinit% = 0
Function HighScoresInterface__clinit%()
    If (HighScoresInterface__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresInterface__sinit = 1
    Return 0
    Return 0
End Function

