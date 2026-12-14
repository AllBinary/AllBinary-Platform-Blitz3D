; jpackage org.allbinary.graphics.form.item
; jclass ABTextItem extends CustomCustomItem implements ABCustomItemInterface
Global ABTextItem__sinit% = 0
Function ABTextItem__clinit%()
    If (ABTextItem__sinit <> 0) Then
        Return 0
    EndIf
    ABTextItem__sinit = 1
    CustomCustomItem__clinit()
    Return 0
    Return 0
End Function
Function ABTextItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABTextItem__init_5%(this%, p_label%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_label%, l_layout%, l_altText%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_label = p_label
    l_layout = p_layout
    l_altText = p_altText
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CustomCustomItem__init_3(this, l_label, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABTextItem__initFields(this)
    Return 0
    Return 0
End Function
Function ABTextItem__new_5%(p_label%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ABTextItem__clinit()
    this = jnew(jcid_ABTextItem, jsize_ABTextItem)
    ABTextItem__init_5(this, p_label, p_layout, p_altText, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABTextItem__m_keyPressed_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    Return 0
    Return 0
End Function
Function ABTextItem__m_paintUnselected_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function ABTextItem__m_getLabelStringComponent_0%(this%)
    Return ABStringComponent__sget_NULL_STRING_COMPONENT()
    Return 0
    Return 0
End Function
Function ABTextItem__m_getMinimumWidth_0%(this%)
    Return CustomCustomItem__m_getMinimumWidth_0(this)
    Return 0
    Return 0
End Function
Function ABTextItem__m_getMinimumHeight_0%(this%)
    Return CustomCustomItem__m_getMinimumHeight_0(this)
    Return 0
    Return 0
End Function
Function ABTextItem__m_getLabel_0%(this%)
    Return CustomCustomItem__m_getLabel_0(this)
    Return 0
    Return 0
End Function
Function ABTextItem__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    CustomCustomItem__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

