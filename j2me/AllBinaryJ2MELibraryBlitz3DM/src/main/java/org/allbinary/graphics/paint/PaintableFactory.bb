; jpackage org.allbinary.graphics.paint
; jclass PaintableFactory extends Object
Global PaintableFactory__sinit% = 0
Function PaintableFactory__clinit%()
    If (PaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaintableFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaintableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaintableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PaintableFactory__initFields(this)
    Return 0
End Function
Function PaintableFactory__new_0%()
    Local this%
    PaintableFactory__clinit()
    this = jnew(jcid_PaintableFactory, jsize_PaintableFactory)
    PaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaintableFactory__m_getInstance_0%(this%)
    Return NullPaintable__s_getInstance_0()
    Return 0
    Return 0
End Function

