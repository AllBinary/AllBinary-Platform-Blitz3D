; jpackage org.allbinary.graphics.form.item
; jclass CommandTextItem extends ABTextItem
; jfield CommandTextItem command
Global CommandTextItem__sinit% = 0
Function CommandTextItem__clinit%()
    If (CommandTextItem__sinit <> 0) Then
        Return 0
    EndIf
    CommandTextItem__sinit = 1
    ABTextItem__clinit()
    Return 0
    Return 0
End Function
Function CommandTextItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function CommandTextItem__init_5%(this%, p_command%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_command%, l_layout%, l_altText%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_command = p_command
    l_layout = p_layout
    l_altText = p_altText
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ABTextItem__init_5(this, jm_getLabel_0(l_command), l_layout, l_altText, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandTextItem__initFields(this)
    CommandTextItem__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function CommandTextItem__new_5%(p_command%, p_layout%, p_altText%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    CommandTextItem__clinit()
    this = jnew(jcid_CommandTextItem, jsize_CommandTextItem)
    CommandTextItem__init_5(this, p_command, p_layout, p_altText, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandTextItem__m_isFocusable_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function CommandTextItem__m_getCommand_0%(this%)
    Return CommandTextItem__uget_command(this)
    Return 0
    Return 0
End Function

