; jpackage org.allbinary.graphics.form.item
; jclass SelectableTextItem extends ABTextItem
Global SelectableTextItem__sinit% = 0
Function SelectableTextItem__clinit%()
    If (SelectableTextItem__sinit <> 0) Then
        Return 0
    EndIf
    SelectableTextItem__sinit = 1
    ABTextItem__clinit()
    Return 0
    Return 0
End Function
Function SelectableTextItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectableTextItem__init_5%(this%, p_label%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_label%, l_layout%, l_altText%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_label = p_label
    l_layout = p_layout
    l_altText = p_altText
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ABTextItem__init_5(this, l_label, l_layout, l_altText, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectableTextItem__initFields(this)
    Return 0
    Return 0
End Function
Function SelectableTextItem__new_5%(p_label%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    SelectableTextItem__clinit()
    this = jnew(jcid_SelectableTextItem, jsize_SelectableTextItem)
    SelectableTextItem__init_5(this, p_label, p_layout, p_altText, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectableTextItem__m_isFocusable_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function SelectableTextItem__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_stringComponent%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_process_1__hO__xGraphics(SelectableTextItem__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringComponent = jm_getLabelStringComponent_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_stringComponent <> 0) Then
        jm_setColor_1__hI(l_graphics, jm_intValue_0(jm_getForegroundBasicColor_0(l_stringComponent)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_drawString_4__hUIII(l_graphics, jm_getLabel_0(this), (l_x + 2), l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

