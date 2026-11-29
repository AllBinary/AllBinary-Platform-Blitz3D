; jpackage org.allbinary.game.score
; jinterface HighScoresFactoryInterface
; jabstract HighScoresFactoryInterface fetchHighScores_2
; jabstract HighScoresFactoryInterface fetchHighScoresPreload_3
; jabstract HighScoresFactoryInterface createHighScoresHelper_0
Global HighScoresFactoryInterface__sinit% = 0
Function HighScoresFactoryInterface__clinit%()
    If (HighScoresFactoryInterface__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresFactoryInterface__sinit = 1
    Return 0
    Return 0
End Function

