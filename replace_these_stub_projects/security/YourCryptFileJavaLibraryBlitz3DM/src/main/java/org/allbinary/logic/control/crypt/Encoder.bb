; jpackage org.allbinary.logic.control.crypt
; jclass Encoder extends Object
Global Encoder__sinit% = 0
Function Encoder__clinit%()
    If (Encoder__sinit <> 0) Then
        Return 0
    EndIf
    Encoder__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Encoder__initFields%(this%)
    Return 0
    Return 0
End Function
Function Encoder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Encoder__initFields(this)
    Return 0
    Return 0
End Function
Function Encoder__new_0%()
    Local this%
    Encoder__clinit()
    this = jnew(jcid_Encoder, jsize_Encoder)
    Encoder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Encoder__s_encode_1__pA%(p_value%)
    Local l_value%
    Encoder__clinit()
    l_value = p_value
    Return 0
    Return 0
    Return 0
End Function
Function Encoder__s_decode_1__pS%(p_value%)
    Local l_value%
    Encoder__clinit()
    l_value = p_value
    Return 0
    Return 0
    Return 0
End Function

