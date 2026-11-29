; jpackage org.allbinary.graphics.form.item.validation
; jclass PasswordValidator extends TextFieldItemValidator
Global PasswordValidator__sinit% = 0
Function PasswordValidator__clinit%()
    If (PasswordValidator__sinit <> 0) Then
        Return 0
    EndIf
    PasswordValidator__sinit = 1
    TextFieldItemValidator__clinit()
    Return 0
    Return 0
End Function
Function PasswordValidator__initFields%(this%)
    Return 0
    Return 0
End Function
Function PasswordValidator__init_4%(this%, p_textFieldItem%, p_min%, p_max%, p_allowOnEmpty%)
    Local l_textFieldItem%, l_min%, l_max%, l_allowOnEmpty%
    l_textFieldItem = p_textFieldItem
    l_min = p_min
    l_max = p_max
    l_allowOnEmpty = p_allowOnEmpty
    TextFieldItemValidator__init_4(this, l_textFieldItem, l_min, l_max, l_allowOnEmpty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PasswordValidator__initFields(this)
    Return 0
    Return 0
End Function
Function PasswordValidator__new_4%(p_textFieldItem%, p_min%, p_max%, p_allowOnEmpty%)
    Local this%
    PasswordValidator__clinit()
    this = jnew(jcid_PasswordValidator, jsize_PasswordValidator)
    PasswordValidator__init_4(this, p_textFieldItem, p_min, p_max, p_allowOnEmpty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

