; jpackage org.allbinary.graphics
; jclass GPoint extends Object
; jfield GPoint x y z
Global GPoint__sinit% = 0
Global GPoint__sv_POINT_LABEL% = 0
Function GPoint__sget_POINT_LABEL%()
    GPoint__clinit()
    Return GPoint__sv_POINT_LABEL
    Return 0
End Function
Function GPoint__sset_POINT_LABEL%(v%)
    GPoint__clinit()
    GPoint__sv_POINT_LABEL = v
    Return v
    Return 0
End Function
Function GPoint__clinit%()
    If (GPoint__sinit <> 0) Then
        Return 0
    EndIf
    GPoint__sinit = 1
    Object__clinit()
    GPoint__sv_POINT_LABEL = jr_str(jls_6211fafcf39bb03d)
    Return 0
    Return 0
End Function
Function GPoint__initFields%(this%)
    Return 0
    Return 0
End Function
Function GPoint__s_getInstance_1__pO%(p_point%)
    Local l_point%
    GPoint__clinit()
    l_point = p_point
    Return GPoint__new_3(jm_getX_0(l_point), jm_getY_0(l_point), jm_getZ_0(l_point))
    Return 0
    Return 0
End Function
Function GPoint__init_3%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GPoint__initFields(this)
    GPoint__uset_x(this, l_x)
    GPoint__uset_y(this, l_y)
    GPoint__uset_z(this, l_z)
    Return 0
    Return 0
End Function
Function GPoint__new_3%(p_x%, p_y%, p_z%)
    Local this%
    GPoint__clinit()
    this = jnew(jcid_GPoint, jsize_GPoint)
    GPoint__init_3(this, p_x, p_y, p_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GPoint__m_getX_0%(this%)
    Return GPoint__uget_x(this)
    Return 0
    Return 0
End Function
Function GPoint__m_getY_0%(this%)
    Return GPoint__uget_y(this)
    Return 0
    Return 0
End Function
Function GPoint__m_getZ_0%(this%)
    Return GPoint__uget_z(this)
    Return 0
    Return 0
End Function
Function GPoint__m_getRawX_0%(this%)
    Return GPoint__uget_x(this)
    Return 0
    Return 0
End Function
Function GPoint__m_getRawY_0%(this%)
    Return GPoint__uget_y(this)
    Return 0
    Return 0
End Function
Function GPoint__m_getRawZ_0%(this%)
    Return GPoint__uget_z(this)
    Return 0
    Return 0
End Function
Function GPoint__m_toString_0%(this%)
    Return GPoint__s_toStringStatic_3__hIII(jm_getX_0(this), jm_getY_0(this), jm_getZ_0(this))
    Return 0
    Return 0
End Function
Function GPoint__s_toStringStatic_3__pIII%(p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%, l_stringBuffer%, l_positionStrings%
    GPoint__clinit()
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_positionStrings = PositionStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GPoint__sget_POINT_LABEL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_X_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Y_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Z_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_6211fafcf39bb03d "Point: "

