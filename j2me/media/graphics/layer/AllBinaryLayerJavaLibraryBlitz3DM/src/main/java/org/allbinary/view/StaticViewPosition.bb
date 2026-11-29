; jpackage org.allbinary.view
; jclass StaticViewPosition extends ViewPosition
Global StaticViewPosition__sinit% = 0
Function StaticViewPosition__clinit%()
    If (StaticViewPosition__sinit <> 0) Then
        Return 0
    EndIf
    StaticViewPosition__sinit = 1
    ViewPosition__clinit()
    Return 0
    Return 0
End Function
Function StaticViewPosition__initFields%(this%)
    Return 0
    Return 0
End Function
Function StaticViewPosition__init_3%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    ViewPosition__init_3(this, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticViewPosition__initFields(this)
    Return 0
    Return 0
End Function
Function StaticViewPosition__new_3%(p_x%, p_y%, p_z%)
    Local this%
    StaticViewPosition__clinit()
    this = jnew(jcid_StaticViewPosition, jsize_StaticViewPosition)
    StaticViewPosition__init_3(this, p_x, p_y, p_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticViewPosition__m_getX_0%(this%)
    Return jm_getRawX_0(this)
    Return 0
    Return 0
End Function
Function StaticViewPosition__m_getY_0%(this%)
    Return jm_getRawY_0(this)
    Return 0
    Return 0
End Function
Function StaticViewPosition__m_getZ_0%(this%)
    Return jm_getRawZ_0(this)
    Return 0
    Return 0
End Function

