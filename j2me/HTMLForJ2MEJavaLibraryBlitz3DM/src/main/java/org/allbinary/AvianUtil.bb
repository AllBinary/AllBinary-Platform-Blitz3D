; jpackage org.allbinary
; jclass AvianUtil extends Object
Global AvianUtil__sinit% = 0
Function AvianUtil__clinit%()
    If (AvianUtil__sinit <> 0) Then
        Return 0
    EndIf
    AvianUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AvianUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AvianUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AvianUtil__initFields(this)
    Return 0
End Function
Function AvianUtil__new_0%()
    Local this%
    AvianUtil__clinit()
    this = jnew(jcid_AvianUtil, jsize_AvianUtil)
    AvianUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AvianUtil__s_isAvian_0%()
    AvianUtil__clinit()
    Return 0
    Return 0
    Return 0
End Function

