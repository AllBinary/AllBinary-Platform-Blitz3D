; jpackage org.allbinary.graphics.paint
; jclass StatePaintable extends Paintable implements StateControlledInterface
Global StatePaintable__sinit% = 0
Function StatePaintable__clinit%()
    If (StatePaintable__sinit <> 0) Then
        Return 0
    EndIf
    StatePaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function StatePaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function StatePaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StatePaintable__initFields(this)
    Return 0
    Return 0
End Function
Function StatePaintable__new_0%()
    Local this%
    StatePaintable__clinit()
    this = jnew(jcid_StatePaintable, jsize_StatePaintable)
    StatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StatePaintable__m_setState_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    Return 0
    Return 0
End Function

