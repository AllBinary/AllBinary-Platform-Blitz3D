; jpackage org.allbinary.input
; jclass TouchJ2ME extends Object
Global TouchJ2ME__sinit% = 0
Function TouchJ2ME__clinit%()
    If (TouchJ2ME__sinit <> 0) Then
        Return 0
    EndIf
    TouchJ2ME__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchJ2ME__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchJ2ME__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchJ2ME__initFields(this)
    Return 0
    Return 0
End Function
Function TouchJ2ME__new_0%()
    Local this%
    TouchJ2ME__clinit()
    this = jnew(jcid_TouchJ2ME, jsize_TouchJ2ME)
    TouchJ2ME__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchJ2ME__m_pointerDragged_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function TouchJ2ME__m_pointerPressed_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function TouchJ2ME__m_pointerReleased_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function

