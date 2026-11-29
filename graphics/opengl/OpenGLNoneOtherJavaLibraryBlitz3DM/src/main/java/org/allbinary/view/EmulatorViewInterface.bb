; jpackage org.allbinary.view
; jinterface EmulatorViewInterface
; jabstract EmulatorViewInterface setMidlet_1
; jabstract EmulatorViewInterface onEmulatorInitComplete_1
; jabstract EmulatorViewInterface onSetDisplayable_1
Global EmulatorViewInterface__sinit% = 0
Function EmulatorViewInterface__clinit%()
    If (EmulatorViewInterface__sinit <> 0) Then
        Return 0
    EndIf
    EmulatorViewInterface__sinit = 1
    Return 0
    Return 0
End Function

