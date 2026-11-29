; jpackage org.allbinary.graphics
; jclass PointFactory extends Object
; jfield PointFactory ZERO_ZERO
Global PointFactory__sinit% = 0
Global PointFactory__sv_instance% = 0
Function PointFactory__sget_instance%()
    PointFactory__clinit()
    Return PointFactory__sv_instance
    Return 0
End Function
Function PointFactory__sset_instance%(v%)
    PointFactory__clinit()
    PointFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PointFactory__clinit%()
    If (PointFactory__sinit <> 0) Then
        Return 0
    EndIf
    PointFactory__sinit = 1
    Object__clinit()
    PointFactory__sv_instance = PointFactory__new_0()
    Return 0
    Return 0
End Function
Function PointFactory__initFields%(this%)
    PointFactory__uset_ZERO_ZERO(this, jm_createXYZ_3__hIII(this, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PointFactory__s_getInstance_0%()
    PointFactory__clinit()
    Return PointFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PointFactory__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function PointFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PointFactory__new_0%()
    Local this%
    PointFactory__clinit()
    this = jnew(jcid_PointFactory, jsize_PointFactory)
    PointFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointFactory__m_createXY_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return GPoint__new_3(l_x, l_y, 0)
    Return 0
    Return 0
End Function
Function PointFactory__m_createXYZ_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Return GPoint__new_3(l_x, l_y, l_z)
    Return 0
    Return 0
End Function

