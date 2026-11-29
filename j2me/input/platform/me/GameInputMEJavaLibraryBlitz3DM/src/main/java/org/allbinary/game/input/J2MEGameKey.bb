; jpackage org.allbinary.game.input
; jclass J2MEGameKey extends Input
Global J2MEGameKey__sinit% = 0
Function J2MEGameKey__clinit%()
    If (J2MEGameKey__sinit <> 0) Then
        Return 0
    EndIf
    J2MEGameKey__sinit = 1
    Input__clinit()
    Return 0
    Return 0
End Function
Function J2MEGameKey__initFields%(this%)
    Return 0
    Return 0
End Function
Function J2MEGameKey__init_2%(this%, p_key%, p_keyName%)
    Local l_key%, l_keyName%, l_id%, l_inputFactory%
    l_key = p_key
    l_keyName = p_keyName
    Input__init_2(this, l_key, l_keyName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    J2MEGameKey__initFields(this)
    l_id = jm_getId_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_id >= 0) Then
        l_inputFactory = InputFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_2__hIO(l_inputFactory, l_id, this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function J2MEGameKey__new_2%(p_key%, p_keyName%)
    Local this%
    J2MEGameKey__clinit()
    this = jnew(jcid_J2MEGameKey, jsize_J2MEGameKey)
    J2MEGameKey__init_2(this, p_key, p_keyName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function J2MEGameKey__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b21b59a52a0cf697)), Input__m_toString_0(this)))
    Return 0
    Return 0
End Function
Function J2MEGameKey__s_getString_1__pI%(p_keyCode%)
    Local l_keyCode%, l_input%
    J2MEGameKey__clinit()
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
; jstr jls_b21b59a52a0cf697 "J2MEGameKey: "

