; jpackage org.allbinary.game.score
; jinterface ScoreableInterface
; jabstract ScoreableInterface getPoints_0
; jabstract ScoreableInterface addPoints_1
; jabstract ScoreableInterface removePoints_1
Global ScoreableInterface__sinit% = 0
Function ScoreableInterface__clinit%()
    If (ScoreableInterface__sinit <> 0) Then
        Return 0
    EndIf
    ScoreableInterface__sinit = 1
    Return 0
    Return 0
End Function

