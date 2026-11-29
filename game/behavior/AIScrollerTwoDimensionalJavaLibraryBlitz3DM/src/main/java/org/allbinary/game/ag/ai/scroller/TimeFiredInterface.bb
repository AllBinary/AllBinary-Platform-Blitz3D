; jpackage org.allbinary.game.ag.ai.scroller
; jinterface TimeFiredInterface
; jabstract TimeFiredInterface getLastFireTime_0
Global TimeFiredInterface__sinit% = 0
Function TimeFiredInterface__clinit%()
    If (TimeFiredInterface__sinit <> 0) Then
        Return 0
    EndIf
    TimeFiredInterface__sinit = 1
    Return 0
    Return 0
End Function

