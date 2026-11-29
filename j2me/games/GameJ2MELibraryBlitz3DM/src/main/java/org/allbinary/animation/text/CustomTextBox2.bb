; jpackage org.allbinary.animation.text
; jclass CustomTextBox2 extends CustomTextBox
Global CustomTextBox2__sinit% = 0
Function CustomTextBox2__clinit%()
    If (CustomTextBox2__sinit <> 0) Then
        Return 0
    EndIf
    CustomTextBox2__sinit = 1
    CustomTextBox__clinit()
    Return 0
    Return 0
End Function
Function CustomTextBox2__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomTextBox2__init_8%(this%, p_cmdListener%, p_label%, p_text%, p_maxSize%, p_constraints%, p_font%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_cmdListener%, l_label%, l_text%, l_maxSize%, l_constraints%, l_font%, l_backgroundBasicColor%
    Local l_foregroundBasicColor%
    l_cmdListener = p_cmdListener
    l_label = p_label
    l_text = p_text
    l_maxSize = p_maxSize
    l_constraints = p_constraints
    l_font = p_font
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CustomTextBox__init_8(this, l_cmdListener, l_label, l_text, l_maxSize, l_constraints, l_font, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBox2__initFields(this)
    jm_setFocus_1__hZ(jm_getTextFieldItem_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBox2__new_8%(p_cmdListener%, p_label%, p_text%, p_maxSize%, p_constraints%, p_font%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    CustomTextBox2__clinit()
    this = jnew(jcid_CustomTextBox2, jsize_CustomTextBox2)
    CustomTextBox2__init_8(this, p_cmdListener, p_label, p_text, p_maxSize, p_constraints, p_font, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

