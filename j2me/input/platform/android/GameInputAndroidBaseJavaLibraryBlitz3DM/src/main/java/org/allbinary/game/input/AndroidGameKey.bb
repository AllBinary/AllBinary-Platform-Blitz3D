; jpackage org.allbinary.game.input
; jclass AndroidGameKey extends Input
Global AndroidGameKey__sinit% = 0
Function AndroidGameKey__clinit%()
    If (AndroidGameKey__sinit <> 0) Then
        Return 0
    EndIf
    AndroidGameKey__sinit = 1
    Input__clinit()
    Return 0
    Return 0
End Function
Function AndroidGameKey__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidGameKey__init_2%(this%, p_keyCode%, p_name%)
    Local l_keyCode%, l_name%, l_inputFactory%
    l_keyCode = p_keyCode
    l_name = p_name
    Input__init_2(this, l_keyCode, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidGameKey__initFields(this)
    l_inputFactory = InputFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jgetf_inputIntegerArray(l_inputFactory), jm_getId_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidGameKey__new_2%(p_keyCode%, p_name%)
    Local this%
    AndroidGameKey__clinit()
    this = jnew(jcid_AndroidGameKey, jsize_AndroidGameKey)
    AndroidGameKey__init_2(this, p_keyCode, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidGameKey__m_toString_0%(this%)
    Return jr_concat(jr_str(jls_be0c9f52d2176243), Input__m_toString_0(this))
    Return 0
    Return 0
End Function
Function AndroidGameKey__s_getString_1__pI%(p_keyCode%)
    Local l_keyCode%, l_input%
    AndroidGameKey__clinit()
    l_keyCode = p_keyCode
    l_input = jm_getInstanceById_1__hI(InputFactory__s_getInstance_0(), l_keyCode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_input <> 0) Then
        Return jm_getName_0(l_input)
    Else
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_be0c9f52d2176243 "AndroidGameKey: "

