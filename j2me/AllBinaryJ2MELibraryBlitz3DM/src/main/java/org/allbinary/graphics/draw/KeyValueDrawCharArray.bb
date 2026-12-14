; jpackage org.allbinary.graphics.draw
; jclass KeyValueDrawCharArray extends Object implements UpdateMyFontInterface
; jfield KeyValueDrawCharArray myFontProcessor LABEL labelX valueX value len
Global KeyValueDrawCharArray__sinit% = 0
Function KeyValueDrawCharArray__clinit%()
    If (KeyValueDrawCharArray__sinit <> 0) Then
        Return 0
    EndIf
    KeyValueDrawCharArray__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KeyValueDrawCharArray__initFields%(this%)
    KeyValueDrawCharArray__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyValueDrawCharArray__uset_value(this, jm_getZeroCharArray_0(CharArrayFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValueDrawCharArray__init_2%(this%, p_label%, p_x%)
    Local l_label%, l_x%
    l_label = p_label
    l_x = p_x
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyValueDrawCharArray__initFields(this)
    KeyValueDrawCharArray__uset_LABEL(this, l_label)
    KeyValueDrawCharArray__uset_labelX(this, l_x)
    Return 0
    Return 0
End Function
Function KeyValueDrawCharArray__new_2%(p_label%, p_x%)
    Local this%
    KeyValueDrawCharArray__clinit()
    this = jnew(jcid_KeyValueDrawCharArray, jsize_KeyValueDrawCharArray)
    KeyValueDrawCharArray__init_2(this, p_label, p_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyValueDrawCharArray__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_labelWidth%
    l_graphics = p_graphics
    l_labelWidth = (jm_stringWidth_1__hS(jm_getFont_0(l_graphics), KeyValueDrawCharArray__uget_LABEL(this)) - jm_length_0(KeyValueDrawCharArray__uget_LABEL(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyValueDrawCharArray__uset_valueX(this, (l_labelWidth + KeyValueDrawCharArray__uget_labelX(this)))
    KeyValueDrawCharArray__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValueDrawCharArray__m_paint_2__pOI%(this%, p_graphics%, p_y%)
    Local l_graphics%, l_y%
    l_graphics = p_graphics
    l_y = p_y
    jm_process_1__hO__xGraphics(KeyValueDrawCharArray__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, KeyValueDrawCharArray__uget_LABEL(this), KeyValueDrawCharArray__uget_labelX(this), l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawChars_6__hAIIIII(l_graphics, KeyValueDrawCharArray__uget_value(this), 0, KeyValueDrawCharArray__uget_len(this), KeyValueDrawCharArray__uget_valueX(this), l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValueDrawCharArray__m_update_2__pAI%(this%, p_value%, p_len%)
    Local l_value%, l_len%
    l_value = p_value
    l_len = p_len
    KeyValueDrawCharArray__uset_value(this, l_value)
    KeyValueDrawCharArray__uset_len(this, l_len)
    Return 0
    Return 0
End Function

