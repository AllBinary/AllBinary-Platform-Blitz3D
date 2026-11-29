; jpackage org.allbinary.view
; jclass ViewPosition extends ViewPositionBase
; jfield ViewPosition allbinaryLayer
Global ViewPosition__sinit% = 0
Function ViewPosition__clinit%()
    If (ViewPosition__sinit <> 0) Then
        Return 0
    EndIf
    ViewPosition__sinit = 1
    ViewPositionBase__clinit()
    Return 0
    Return 0
End Function
Function ViewPosition__initFields%(this%)
    ViewPosition__uset_allbinaryLayer(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ViewPosition__s_getInstanceD_0%()
    ViewPosition__clinit()
    Return ViewPosition__new_3(0, 0, 0)
    Return 0
    Return 0
End Function
Function ViewPosition__init_3%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    ViewPositionBase__init_3(this, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewPosition__initFields(this)
    Return 0
    Return 0
End Function
Function ViewPosition__new_3%(p_x%, p_y%, p_z%)
    Local this%
    ViewPosition__clinit()
    this = jnew(jcid_ViewPosition, jsize_ViewPosition)
    ViewPosition__init_3(this, p_x, p_y, p_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewPosition__m_getX_0%(this%)
    Return jm_getXP_0(ViewPosition__uget_allbinaryLayer(this))
    Return 0
    Return 0
End Function
Function ViewPosition__m_getY_0%(this%)
    Return jm_getYP_0(ViewPosition__uget_allbinaryLayer(this))
    Return 0
    Return 0
End Function
Function ViewPosition__m_getZ_0%(this%)
    Return jm_getZP_0(ViewPosition__uget_allbinaryLayer(this))
    Return 0
    Return 0
End Function
Function ViewPosition__m_getX2_0%(this%)
    Return (jm_getX_0(this) + jm_getWidth_0(ViewPosition__uget_allbinaryLayer(this)))
    Return 0
    Return 0
End Function
Function ViewPosition__m_getY2_0%(this%)
    Return (jm_getY_0(this) + jm_getHeight_0(ViewPosition__uget_allbinaryLayer(this)))
    Return 0
    Return 0
End Function
Function ViewPosition__m_getZ2_0%(this%)
    Return ((jm_getZ_0(this) + jm_getDepth_0(ViewPosition__uget_allbinaryLayer(this))))
    Return 0
    Return 0
End Function
Function ViewPosition__m_setAllbinaryLayer_1__pO%(this%, p_allbinaryLayer%)
    Local l_allbinaryLayer%
    l_allbinaryLayer = p_allbinaryLayer
    ViewPosition__uset_allbinaryLayer(this, l_allbinaryLayer)
    Return 0
    Return 0
End Function

