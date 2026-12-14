; jpackage org.allbinary.graphics.draw
; jclass KeyValueDrawString extends Object implements UpdateMyFontInterface
; jfield KeyValueDrawString myFontProcessor LABEL labelX valueX value
Global KeyValueDrawString__sinit% = 0
Function KeyValueDrawString__clinit%()
    If (KeyValueDrawString__sinit <> 0) Then
        Return 0
    EndIf
    KeyValueDrawString__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KeyValueDrawString__initFields%(this%)
    KeyValueDrawString__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyValueDrawString__uset_value(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValueDrawString__init_2%(this%, p_label%, p_x%)
    Local l_label%, l_x%
    l_label = p_label
    l_x = p_x
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyValueDrawString__initFields(this)
    KeyValueDrawString__uset_LABEL(this, l_label)
    KeyValueDrawString__uset_labelX(this, l_x)
    Return 0
    Return 0
End Function
Function KeyValueDrawString__new_2%(p_label%, p_x%)
    Local this%
    KeyValueDrawString__clinit()
    this = jnew(jcid_KeyValueDrawString, jsize_KeyValueDrawString)
    KeyValueDrawString__init_2(this, p_label, p_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyValueDrawString__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_labelWidth%
    l_graphics = p_graphics
    l_labelWidth = (jm_stringWidth_1__hS(jm_getFont_0(l_graphics), KeyValueDrawString__uget_LABEL(this)) - jm_length_0(KeyValueDrawString__uget_LABEL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyValueDrawString__uset_valueX(this, (l_labelWidth + KeyValueDrawString__uget_labelX(this)))
    KeyValueDrawString__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValueDrawString__m_paint_2__pOI%(this%, p_graphics%, p_y%)
    Local l_graphics%, l_y%
    l_graphics = p_graphics
    l_y = p_y
    jm_process_1__hO__xGraphics(KeyValueDrawString__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, KeyValueDrawString__uget_LABEL(this), KeyValueDrawString__uget_labelX(this), l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, KeyValueDrawString__uget_value(this), KeyValueDrawString__uget_valueX(this), l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValueDrawString__m_update_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    KeyValueDrawString__uset_value(this, l_value)
    Return 0
    Return 0
End Function

