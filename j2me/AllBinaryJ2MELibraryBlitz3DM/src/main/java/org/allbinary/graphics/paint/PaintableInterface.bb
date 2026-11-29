; jpackage org.allbinary.graphics.paint
; jinterface PaintableInterface
; jabstract PaintableInterface paint_1
; jabstract PaintableInterface paintThreed_1
Global PaintableInterface__sinit% = 0
Function PaintableInterface__clinit%()
    If (PaintableInterface__sinit <> 0) Then
        Return 0
    EndIf
    PaintableInterface__sinit = 1
    Return 0
    Return 0
End Function

