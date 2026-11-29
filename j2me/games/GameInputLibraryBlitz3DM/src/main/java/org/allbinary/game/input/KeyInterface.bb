; jpackage org.allbinary.game.input
; jinterface KeyInterface
; jabstract KeyInterface keyPressed_1
; jabstract KeyInterface keyReleased_1
; jabstract KeyInterface keyPressedByDevice_2
; jabstract KeyInterface keyReleasedByDevice_2
Global KeyInterface__sinit% = 0
Function KeyInterface__clinit%()
    If (KeyInterface__sinit <> 0) Then
        Return 0
    EndIf
    KeyInterface__sinit = 1
    Return 0
    Return 0
End Function

