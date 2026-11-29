; jpackage org.allbinary.graphics.displayable
; jinterface ScalableListener
; jabstract ScalableListener getRatio_1
; jabstract ScalableListener getLeft_1
; jabstract ScalableListener getTop_1
; jabstract ScalableListener scale_1
Global ScalableListener__sinit% = 0
Function ScalableListener__clinit%()
    If (ScalableListener__sinit <> 0) Then
        Return 0
    EndIf
    ScalableListener__sinit = 1
    Return 0
    Return 0
End Function

