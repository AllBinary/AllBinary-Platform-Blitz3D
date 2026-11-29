; jpackage org.allbinary.graphics.paint
; jclass ProcessPaintable extends Paintable
Global ProcessPaintable__sinit% = 0
Function ProcessPaintable__clinit%()
    If (ProcessPaintable__sinit <> 0) Then
        Return 0
    EndIf
    ProcessPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function ProcessPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProcessPaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ProcessPaintable__initFields(this)
    Return 0
End Function
Function ProcessPaintable__new_0%()
    Local this%
    ProcessPaintable__clinit()
    this = jnew(jcid_ProcessPaintable, jsize_ProcessPaintable)
    ProcessPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProcessPaintable__m_process_0%(this%)
    Return 0
    Return 0
End Function

