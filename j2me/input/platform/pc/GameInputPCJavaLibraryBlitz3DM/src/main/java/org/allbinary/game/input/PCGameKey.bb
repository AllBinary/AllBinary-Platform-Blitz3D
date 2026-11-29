; jpackage org.allbinary.game.input
; jclass PCGameKey extends Input
Global PCGameKey__sinit% = 0
Function PCGameKey__clinit%()
    If (PCGameKey__sinit <> 0) Then
        Return 0
    EndIf
    PCGameKey__sinit = 1
    Input__clinit()
    Return 0
    Return 0
End Function
Function PCGameKey__initFields%(this%)
    Return 0
    Return 0
End Function
Function PCGameKey__init_2%(this%, p_keyCode%, p_name%)
    Local l_keyCode%, l_name%, l_id%
    l_keyCode = p_keyCode
    l_name = p_name
    Input__init_2(this, l_keyCode, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCGameKey__initFields(this)
    l_id = jm_getId_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_id >= 0) Then
        jm_add_2__hIO(InputFactory__s_getInstance_0(), l_id, this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PCGameKey__new_2%(p_keyCode%, p_name%)
    Local this%
    PCGameKey__clinit()
    this = jnew(jcid_PCGameKey, jsize_PCGameKey)
    PCGameKey__init_2(this, p_keyCode, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCGameKey__m_toString_0%(this%)
    Return jr_concat(jr_str(jls_528b8a397d8a07c1), Input__m_toString_0(this))
    Return 0
    Return 0
End Function
Function PCGameKey__s_getString_1__pI%(p_keyCode%)
    Local l_keyCode%, l_input%
    PCGameKey__clinit()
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
; jstr jls_528b8a397d8a07c1 "PCGameKey: "

