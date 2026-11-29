; jpackage org.allbinary.graphics.displayable.screen
; jclass DisplayPointScalar extends Object
Global DisplayPointScalar__sinit% = 0
Global DisplayPointScalar__sv_instance% = 0
Function DisplayPointScalar__sget_instance%()
    DisplayPointScalar__clinit()
    Return DisplayPointScalar__sv_instance
    Return 0
End Function
Function DisplayPointScalar__sset_instance%(v%)
    DisplayPointScalar__clinit()
    DisplayPointScalar__sv_instance = v
    Return v
    Return 0
End Function
Function DisplayPointScalar__clinit%()
    If (DisplayPointScalar__sinit <> 0) Then
        Return 0
    EndIf
    DisplayPointScalar__sinit = 1
    Object__clinit()
    DisplayPointScalar__sv_instance = DisplayPointScalar__new_0()
    Return 0
    Return 0
End Function
Function DisplayPointScalar__initFields%(this%)
    Return 0
    Return 0
End Function
Function DisplayPointScalar__s_getInstance_0%()
    DisplayPointScalar__clinit()
    Return DisplayPointScalar__sget_instance()
    Return 0
    Return 0
End Function
Function DisplayPointScalar__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayPointScalar__initFields(this)
    Return 0
    Return 0
End Function
Function DisplayPointScalar__new_0%()
    Local this%
    DisplayPointScalar__clinit()
    this = jnew(jcid_DisplayPointScalar, jsize_DisplayPointScalar)
    DisplayPointScalar__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DisplayPointScalar__m_processX_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return l_value
    Return 0
    Return 0
End Function
Function DisplayPointScalar__m_processY_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return l_value
    Return 0
    Return 0
End Function
Function DisplayPointScalar__m_process_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    Return l_point
    Return 0
    Return 0
End Function

