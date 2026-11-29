; jpackage org.allbinary.graphics.form.item
; jclass ABCustomItem extends Object
Global ABCustomItem__sinit% = 0
Global ABCustomItem__sv_NULL_CUSTOM_ITEM% = 0
Function ABCustomItem__sget_NULL_CUSTOM_ITEM%()
    ABCustomItem__clinit()
    Return ABCustomItem__sv_NULL_CUSTOM_ITEM
    Return 0
End Function
Function ABCustomItem__sset_NULL_CUSTOM_ITEM%(v%)
    ABCustomItem__clinit()
    ABCustomItem__sv_NULL_CUSTOM_ITEM = v
    Return v
    Return 0
End Function
Function ABCustomItem__clinit%()
    If (ABCustomItem__sinit <> 0) Then
        Return 0
    EndIf
    ABCustomItem__sinit = 1
    Object__clinit()
    ABCustomItem__sv_NULL_CUSTOM_ITEM = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ABCustomItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABCustomItem__s_getNullInstance_0%()
    ABCustomItem__clinit()
    If (ABCustomItem__sget_NULL_CUSTOM_ITEM() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        ABCustomItem__sset_NULL_CUSTOM_ITEM(ABCustomItem__new_3(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ABCustomItem__sget_NULL_CUSTOM_ITEM()
    Return 0
    Return 0
End Function
Function ABCustomItem__init_3%(this%, p_label%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_label%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_label = p_label
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABCustomItem__initFields(this)
    Return 0
    Return 0
End Function
Function ABCustomItem__new_3%(p_label%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ABCustomItem__clinit()
    this = jnew(jcid_ABCustomItem, jsize_ABCustomItem)
    ABCustomItem__init_3(this, p_label, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABCustomItem__m_setOwner_1__pO%(this%, p_owner%)
    Local l_owner%
    l_owner = p_owner
    Return 0
    Return 0
End Function
Function ABCustomItem__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function ABCustomItem__m_paintUnselected_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function ABCustomItem__m_isFocusable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ABCustomItem__m_getLabel_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ABCustomItem__m_setLabel_1__pS%(this%, p_label%)
    Local l_label%
    l_label = p_label
    Return 0
    Return 0
End Function
Function ABCustomItem__m_getHeight_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ABCustomItem__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    Return 0
    Return 0
End Function
Function ABCustomItem__m_getValue_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ABCustomItem__m_setValue_1__pD%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function
Function ABCustomItem__m_getMinimumWidth_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ABCustomItem__m_getMinimumHeight_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ABCustomItem__m_preMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

