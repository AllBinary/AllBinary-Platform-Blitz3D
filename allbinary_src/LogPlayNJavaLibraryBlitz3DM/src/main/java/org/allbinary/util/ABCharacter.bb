; jpackage org.allbinary.util
; jclass ABCharacter extends Object
Global ABCharacter__sinit% = 0
Function ABCharacter__clinit%()
    If (ABCharacter__sinit <> 0) Then
        Return 0
    EndIf
    ABCharacter__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ABCharacter__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABCharacter__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABCharacter__initFields(this)
    Return 0
End Function
Function ABCharacter__new_0%()
    Local this%
    ABCharacter__clinit()
    this = jnew(jcid_ABCharacter, jsize_ABCharacter)
    ABCharacter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABCharacter__s_toString_1__pC%(p_ch%)
    Local l_ch%
    ABCharacter__clinit()
    l_ch = p_ch
    Return jr_strOfChar(l_ch)
    Return 0
    Return 0
End Function

