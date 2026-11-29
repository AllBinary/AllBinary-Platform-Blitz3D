; jpackage org.allbinary.game.input
; jinterface TestInputInterface extends PaintableInterface
; jabstract TestInputInterface up_0
; jabstract TestInputInterface down_0
; jabstract TestInputInterface left_0
; jabstract TestInputInterface right_0
; jabstract TestInputInterface strafeLeft_0
; jabstract TestInputInterface strafeRight_0
Global TestInputInterface__sinit% = 0
Function TestInputInterface__clinit%()
    If (TestInputInterface__sinit <> 0) Then
        Return 0
    EndIf
    TestInputInterface__sinit = 1
    Return 0
    Return 0
End Function

