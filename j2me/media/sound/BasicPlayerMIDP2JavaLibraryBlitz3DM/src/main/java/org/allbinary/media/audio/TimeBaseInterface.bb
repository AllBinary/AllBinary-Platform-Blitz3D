; jpackage org.allbinary.media.audio
; jinterface TimeBaseInterface
; jabstract TimeBaseInterface getTimeBase_0
; jabstract TimeBaseInterface setTimeBase_1
Global TimeBaseInterface__sinit% = 0
Function TimeBaseInterface__clinit%()
    If (TimeBaseInterface__sinit <> 0) Then
        Return 0
    EndIf
    TimeBaseInterface__sinit = 1
    Return 0
    Return 0
End Function

