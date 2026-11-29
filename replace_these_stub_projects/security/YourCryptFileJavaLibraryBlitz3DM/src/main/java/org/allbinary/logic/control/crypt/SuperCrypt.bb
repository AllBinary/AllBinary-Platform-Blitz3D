; jpackage org.allbinary.logic.control.crypt
; jclass SuperCrypt extends Object
Global SuperCrypt__sinit% = 0
Global SuperCrypt__sv_KEYMAX% = 0
Function SuperCrypt__sget_KEYMAX%()
    SuperCrypt__clinit()
    Return SuperCrypt__sv_KEYMAX
    Return 0
End Function
Function SuperCrypt__sset_KEYMAX%(v%)
    SuperCrypt__clinit()
    SuperCrypt__sv_KEYMAX = v
    Return v
    Return 0
End Function
Function SuperCrypt__clinit%()
    If (SuperCrypt__sinit <> 0) Then
        Return 0
    EndIf
    SuperCrypt__sinit = 1
    Object__clinit()
    SuperCrypt__sv_KEYMAX = 0
    Return 0
    Return 0
End Function
Function SuperCrypt__initFields%(this%)
    Return 0
    Return 0
End Function
Function SuperCrypt__init_1%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SuperCrypt__initFields(this)
    Return 0
    Return 0
End Function
Function SuperCrypt__new_1%(p_key%)
    Local this%
    SuperCrypt__clinit()
    this = jnew(jcid_SuperCrypt, jsize_SuperCrypt)
    SuperCrypt__init_1(this, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SuperCrypt__m_encrypt_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
    Return 0
End Function
Function SuperCrypt__m_decrypt_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
    Return 0
End Function

