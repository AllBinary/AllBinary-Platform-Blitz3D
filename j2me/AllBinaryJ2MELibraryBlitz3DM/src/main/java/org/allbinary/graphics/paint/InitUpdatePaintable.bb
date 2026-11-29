; jpackage org.allbinary.graphics.paint
; jclass InitUpdatePaintable extends Paintable implements InitUpdatePaintableInterface
Global InitUpdatePaintable__sinit% = 0
Function InitUpdatePaintable__clinit%()
    If (InitUpdatePaintable__sinit <> 0) Then
        Return 0
    EndIf
    InitUpdatePaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function InitUpdatePaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitUpdatePaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitUpdatePaintable__initFields(this)
    Return 0
    Return 0
End Function
Function InitUpdatePaintable__new_0%()
    Local this%
    InitUpdatePaintable__clinit()
    this = jnew(jcid_InitUpdatePaintable, jsize_InitUpdatePaintable)
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitUpdatePaintable__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function InitUpdatePaintable__m_update_0%(this%)
    Return 0
    Return 0
End Function

