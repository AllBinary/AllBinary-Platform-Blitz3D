; jpackage org.allbinary.game.score
; jinterface HighScoresHelperBaseInterface extends HighScoresResultsListener
; jabstract HighScoresHelperBaseInterface setSelectedHighScores_1
; jabstract HighScoresHelperBaseInterface getHighScoresArray_0
; jabstract HighScoresHelperBaseInterface getSelectedHighScores_0
Global HighScoresHelperBaseInterface__sinit% = 0
Function HighScoresHelperBaseInterface__clinit%()
    If (HighScoresHelperBaseInterface__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresHelperBaseInterface__sinit = 1
    Return 0
    Return 0
End Function

