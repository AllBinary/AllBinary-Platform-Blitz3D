; jpackage org.allbinary.graphics.form.item
; jclass ABStringComponent extends Object
Global ABStringComponent__sinit% = 0
Global ABStringComponent__sv_NULL_STRING_COMPONENT% = 0
Function ABStringComponent__sget_NULL_STRING_COMPONENT%()
    ABStringComponent__clinit()
    Return ABStringComponent__sv_NULL_STRING_COMPONENT
    Return 0
End Function
Function ABStringComponent__sset_NULL_STRING_COMPONENT%(v%)
    ABStringComponent__clinit()
    ABStringComponent__sv_NULL_STRING_COMPONENT = v
    Return v
    Return 0
End Function
Function ABStringComponent__clinit%()
    If (ABStringComponent__sinit <> 0) Then
        Return 0
    EndIf
    ABStringComponent__sinit = 1
    Object__clinit()
    ABStringComponent__sv_NULL_STRING_COMPONENT = ABStringComponent__new_2(jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function ABStringComponent__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABStringComponent__m_getBackgroundBasicColor_0%(this%)
    Return jgetf_WHITE(BasicColorFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ABStringComponent__init_2%(this%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_backgroundBasicColor%, l_foregroundBasicColor%
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABStringComponent__initFields(this)
    Return 0
    Return 0
End Function
Function ABStringComponent__new_2%(p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ABStringComponent__clinit()
    this = jnew(jcid_ABStringComponent, jsize_ABStringComponent)
    ABStringComponent__init_2(this, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABStringComponent__m_getForegroundBasicColor_0%(this%)
    Return jgetf_WHITE(BasicColorFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ABStringComponent__m_setForegroundBasicColor_1__pO%(this%, p_foregroundBasicColor%)
    Local l_foregroundBasicColor%
    l_foregroundBasicColor = p_foregroundBasicColor
    Return 0
    Return 0
End Function

