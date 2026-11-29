; jpackage org.allbinary.animation.text
; jinterface TextInterface
; jabstract TextInterface setTextWithOnMeasure_2
; jabstract TextInterface getText_0
; jabstract TextInterface setText_1
; jabstract TextInterface getFontHeight_0
; jabstract TextInterface getWidth_0
Global TextInterface__sinit% = 0
Function TextInterface__clinit%()
    If (TextInterface__sinit <> 0) Then
        Return 0
    EndIf
    TextInterface__sinit = 1
    Return 0
    Return 0
End Function

