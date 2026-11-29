; jpackage org.allbinary.graphics.form.item.validation
; jclass UsernameValidator extends TextFieldItemValidator
Global UsernameValidator__sinit% = 0
Function UsernameValidator__clinit%()
    If (UsernameValidator__sinit <> 0) Then
        Return 0
    EndIf
    UsernameValidator__sinit = 1
    TextFieldItemValidator__clinit()
    Return 0
    Return 0
End Function
Function UsernameValidator__initFields%(this%)
    Return 0
    Return 0
End Function
Function UsernameValidator__init_4%(this%, p_textFieldItem%, p_min%, p_max%, p_allowOnEmpty%)
    Local l_textFieldItem%, l_min%, l_max%, l_allowOnEmpty%
    l_textFieldItem = p_textFieldItem
    l_min = p_min
    l_max = p_max
    l_allowOnEmpty = p_allowOnEmpty
    TextFieldItemValidator__init_4(this, l_textFieldItem, l_min, l_max, l_allowOnEmpty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UsernameValidator__initFields(this)
    Return 0
    Return 0
End Function
Function UsernameValidator__new_4%(p_textFieldItem%, p_min%, p_max%, p_allowOnEmpty%)
    Local this%
    UsernameValidator__clinit()
    this = jnew(jcid_UsernameValidator, jsize_UsernameValidator)
    UsernameValidator__init_4(this, p_textFieldItem, p_min, p_max, p_allowOnEmpty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

