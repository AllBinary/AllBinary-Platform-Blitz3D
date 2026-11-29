; jpackage org.allbinary.logic.control.crypt.jcehelper
; jclass AbCrypt extends Object
Global AbCrypt__sinit% = 0
Function AbCrypt__clinit%()
    If (AbCrypt__sinit <> 0) Then
        Return 0
    EndIf
    AbCrypt__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbCrypt__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbCrypt__init_2%(this%, p_algorithm%, p_key%)
    Local l_algorithm%, l_key%
    l_algorithm = p_algorithm
    l_key = p_key
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbCrypt__initFields(this)
    Return 0
    Return 0
End Function
Function AbCrypt__new_2%(p_algorithm%, p_key%)
    Local this%
    AbCrypt__clinit()
    this = jnew(jcid_AbCrypt, jsize_AbCrypt)
    AbCrypt__init_2(this, p_algorithm, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbCrypt__m_encrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    Return 0
    Return 0
    Return 0
End Function
Function AbCrypt__m_decrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    Return 0
    Return 0
    Return 0
End Function
Function AbCrypt__m_mutilate_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    Return 0
    Return 0
    Return 0
End Function

