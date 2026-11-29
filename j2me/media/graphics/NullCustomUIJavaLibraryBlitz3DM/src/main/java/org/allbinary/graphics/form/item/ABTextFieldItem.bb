; jpackage org.allbinary.graphics.form.item
; jclass ABTextFieldItem extends ABTextItem
; jfield ABTextFieldItem font
Global ABTextFieldItem__sinit% = 0
Function ABTextFieldItem__clinit%()
    If (ABTextFieldItem__sinit <> 0) Then
        Return 0
    EndIf
    ABTextFieldItem__sinit = 1
    ABTextItem__clinit()
    Return 0
    Return 0
End Function
Function ABTextFieldItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABTextFieldItem__init_10%(this%, p_canvas%, p_visitor%, p_label%, p_value%, p_maxSize%, p_layout%, p_altText%, p_font%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_canvas%, l_visitor%, l_label%, l_value%, l_maxSize%, l_layout%, l_altText%, l_font%
    Local l_backgroundBasicColor%, l_foregroundBasicColor%
    l_canvas = p_canvas
    l_visitor = p_visitor
    l_label = p_label
    l_value = p_value
    l_maxSize = p_maxSize
    l_layout = p_layout
    l_altText = p_altText
    l_font = p_font
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ABTextItem__init_5(this, l_label, l_layout, l_altText, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABTextFieldItem__initFields(this)
    ABTextFieldItem__uset_font(this, l_font)
    Return 0
    Return 0
End Function
Function ABTextFieldItem__new_10%(p_canvas%, p_visitor%, p_label%, p_value%, p_maxSize%, p_layout%, p_altText%, p_font%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ABTextFieldItem__clinit()
    this = jnew(jcid_ABTextFieldItem, jsize_ABTextFieldItem)
    ABTextFieldItem__init_10(this, p_canvas, p_visitor, p_label, p_value, p_maxSize, p_layout, p_altText, p_font, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABTextFieldItem__m_getLabel_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ABTextFieldItem__m_setLabel_1__pS%(this%, p_label%)
    Local l_label%
    l_label = p_label
    Return 0
    Return 0
End Function
Function ABTextFieldItem__m_getString_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ABTextFieldItem__m_setString_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    Return 0
    Return 0
End Function
Function ABTextFieldItem__m_setFocus_1__pZ%(this%, p_state%)
    Local l_state%
    l_state = p_state
    Return 0
    Return 0
End Function
Function ABTextFieldItem__m_getFontHeight_0%(this%)
    Return jm_getHeight_0(ABTextFieldItem__uget_font(this))
    Return 0
    Return 0
End Function
Function ABTextFieldItem__m_setBackgroundBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function ABTextFieldItem__m_setForegroundBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function

