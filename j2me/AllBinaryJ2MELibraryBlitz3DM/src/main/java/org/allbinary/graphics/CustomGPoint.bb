; jpackage org.allbinary.graphics
; jclass CustomGPoint extends GPoint
; jfield CustomGPoint cx cy cz
Global CustomGPoint__sinit% = 0
Global CustomGPoint__sv_NULL_CUSTOM_POINT% = 0
Function CustomGPoint__sget_NULL_CUSTOM_POINT%()
    CustomGPoint__clinit()
    Return CustomGPoint__sv_NULL_CUSTOM_POINT
    Return 0
End Function
Function CustomGPoint__sset_NULL_CUSTOM_POINT%(v%)
    CustomGPoint__clinit()
    CustomGPoint__sv_NULL_CUSTOM_POINT = v
    Return v
    Return 0
End Function
Function CustomGPoint__clinit%()
    If (CustomGPoint__sinit <> 0) Then
        Return 0
    EndIf
    CustomGPoint__sinit = 1
    GPoint__clinit()
    CustomGPoint__sv_NULL_CUSTOM_POINT = CustomGPoint__new_3(0, 0, 0)
    Return 0
    Return 0
End Function
Function CustomGPoint__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomGPoint__s_getInstance_1__pO%(p_point%)
    Local l_point%
    CustomGPoint__clinit()
    l_point = p_point
    Return CustomGPoint__new_3(jm_getX_0(l_point), jm_getY_0(l_point), jm_getZ_0(l_point))
    Return 0
    Return 0
End Function
Function CustomGPoint__s_getInstance3_2__pII%(p_x%, p_y%)
    Local l_x%, l_y%
    CustomGPoint__clinit()
    l_x = p_x
    l_y = p_y
    Return CustomGPoint__new_3(l_x, l_y, 3)
    Return 0
    Return 0
End Function
Function CustomGPoint__init_3%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    GPoint__init_3(this, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomGPoint__initFields(this)
    Return 0
    Return 0
End Function
Function CustomGPoint__new_3%(p_x%, p_y%, p_z%)
    Local this%
    CustomGPoint__clinit()
    this = jnew(jcid_CustomGPoint, jsize_CustomGPoint)
    CustomGPoint__init_3(this, p_x, p_y, p_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomGPoint__m_setX_1__pI%(this%, p_x%)
    Local l_x%
    l_x = p_x
    CustomGPoint__uset_cx(this, l_x)
    Return 0
    Return 0
End Function
Function CustomGPoint__m_getX_0%(this%)
    Return CustomGPoint__uget_cx(this)
    Return 0
    Return 0
End Function
Function CustomGPoint__m_setY_1__pI%(this%, p_y%)
    Local l_y%
    l_y = p_y
    CustomGPoint__uset_cy(this, l_y)
    Return 0
    Return 0
End Function
Function CustomGPoint__m_getY_0%(this%)
    Return CustomGPoint__uget_cy(this)
    Return 0
    Return 0
End Function
Function CustomGPoint__m_setZ_1__pI%(this%, p_z%)
    Local l_z%
    l_z = p_z
    CustomGPoint__uset_cz(this, l_z)
    Return 0
    Return 0
End Function
Function CustomGPoint__m_getZ_0%(this%)
    Return CustomGPoint__uget_cz(this)
    Return 0
    Return 0
End Function

