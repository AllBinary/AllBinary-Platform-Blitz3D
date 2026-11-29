; jpackage org.allbinary.view
; jclass ViewPositionBase extends GPoint
Global ViewPositionBase__sinit% = 0
Global ViewPositionBase__sv_NULL_VIEW_POSITION% = 0
Function ViewPositionBase__sget_NULL_VIEW_POSITION%()
    ViewPositionBase__clinit()
    Return ViewPositionBase__sv_NULL_VIEW_POSITION
    Return 0
End Function
Function ViewPositionBase__sset_NULL_VIEW_POSITION%(v%)
    ViewPositionBase__clinit()
    ViewPositionBase__sv_NULL_VIEW_POSITION = v
    Return v
    Return 0
End Function
Function ViewPositionBase__clinit%()
    If (ViewPositionBase__sinit <> 0) Then
        Return 0
    EndIf
    ViewPositionBase__sinit = 1
    GPoint__clinit()
    ViewPositionBase__sv_NULL_VIEW_POSITION = ViewPositionBase__new_3(0, 0, 0)
    Return 0
    Return 0
End Function
Function ViewPositionBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewPositionBase__init_3%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    GPoint__init_3(this, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewPositionBase__initFields(this)
    Return 0
    Return 0
End Function
Function ViewPositionBase__new_3%(p_x%, p_y%, p_z%)
    Local this%
    ViewPositionBase__clinit()
    this = jnew(jcid_ViewPositionBase, jsize_ViewPositionBase)
    ViewPositionBase__init_3(this, p_x, p_y, p_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewPositionBase__m_getX2_0%(this%)
    Return jm_getX_0(this)
    Return 0
    Return 0
End Function
Function ViewPositionBase__m_getY2_0%(this%)
    Return jm_getY_0(this)
    Return 0
    Return 0
End Function
Function ViewPositionBase__m_getZ2_0%(this%)
    Return jm_getZ_0(this)
    Return 0
    Return 0
End Function
Function ViewPositionBase__m_setAllbinaryLayer_1__pO%(this%, p_allbinaryLayer%)
    Local l_allbinaryLayer%
    l_allbinaryLayer = p_allbinaryLayer
    Return 0
    Return 0
End Function

