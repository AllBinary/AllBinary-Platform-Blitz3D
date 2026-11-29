; jpackage org.allbinary.game.input
; jclass Input extends Object
; jfield Input id name
Global Input__sinit% = 0
Function Input__clinit%()
    If (Input__sinit <> 0) Then
        Return 0
    EndIf
    Input__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Input__initFields%(this%)
    Input__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Input__init_2%(this%, p_id%, p_name%)
    Local l_id%, l_name%
    l_id = p_id
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Input__initFields(this)
    jm_setId_1__hI(this, l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Input__new_2%(p_id%, p_name%)
    Local this%
    Input__clinit()
    this = jnew(jcid_Input, jsize_Input)
    Input__init_2(this, p_id, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Input__m_getId_0%(this%)
    Return Input__uget_id(this)
    Return 0
    Return 0
End Function
Function Input__m_setId_1__pI%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Input__uset_id(this, l_key)
    Return 0
    Return 0
End Function
Function Input__m_getName_0%(this%)
    Return Input__uget_name(this)
    Return 0
    Return 0
End Function
Function Input__m_setName_1__pS%(this%, p_keyName%)
    Local l_keyName%
    l_keyName = p_keyName
    Input__uset_name(this, l_keyName)
    Return 0
    Return 0
End Function
Function Input__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ade219425cdcce27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3294958b816f762c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getId_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_3294958b816f762c " Id: "
; jstr jls_ade219425cdcce27 "Name: "

