; jpackage org.allbinary.logic.system.security.crypt.jcehelper
; jclass NoCrypt extends Object implements CryptInterface
Global NoCrypt__sinit% = 0
Function NoCrypt__clinit%()
    If (NoCrypt__sinit <> 0) Then
        Return 0
    EndIf
    NoCrypt__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NoCrypt__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoCrypt__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoCrypt__initFields(this)
    Return 0
End Function
Function NoCrypt__new_0%()
    Local this%
    NoCrypt__clinit()
    this = jnew(jcid_NoCrypt, jsize_NoCrypt)
    NoCrypt__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoCrypt__m_encrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    Return l_array
    Return 0
    Return 0
End Function
Function NoCrypt__m_decrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    Return l_array
    Return 0
    Return 0
End Function

