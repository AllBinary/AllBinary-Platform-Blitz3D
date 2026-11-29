; jpackage org.allbinary.game.layer.special
; jinterface SpecialGameInputInterface extends PaintableInterface
; jabstract SpecialGameInputInterface up_0
; jabstract SpecialGameInputInterface down_0
; jabstract SpecialGameInputInterface right_0
; jabstract SpecialGameInputInterface left_0
; jabstract SpecialGameInputInterface strafeLeft_0
; jabstract SpecialGameInputInterface strafeRight_0
; jabstract SpecialGameInputInterface fire_2
; jabstract SpecialGameInputInterface special1_2
; jabstract SpecialGameInputInterface special2_2
; jabstract SpecialGameInputInterface special3_2
; jabstract SpecialGameInputInterface special4_2
; jabstract SpecialGameInputInterface special5_2
Global SpecialGameInputInterface__sinit% = 0
Function SpecialGameInputInterface__clinit%()
    If (SpecialGameInputInterface__sinit <> 0) Then
        Return 0
    EndIf
    SpecialGameInputInterface__sinit = 1
    Return 0
    Return 0
End Function

