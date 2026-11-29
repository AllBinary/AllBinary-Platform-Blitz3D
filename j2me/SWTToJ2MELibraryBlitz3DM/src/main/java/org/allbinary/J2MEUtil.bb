; jpackage org.allbinary
; jclass J2MEUtil extends Object
Global J2MEUtil__sinit% = 0
Function J2MEUtil__clinit%()
    If (J2MEUtil__sinit <> 0) Then
        Return 0
    EndIf
    J2MEUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function J2MEUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function J2MEUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    J2MEUtil__initFields(this)
    Return 0
    Return 0
End Function
Function J2MEUtil__new_0%()
    Local this%
    J2MEUtil__clinit()
    this = jnew(jcid_J2MEUtil, jsize_J2MEUtil)
    J2MEUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function J2MEUtil__s_isJ2ME_0%()
    J2MEUtil__clinit()
    Return 0
    Return 0
    Return 0
End Function
Function J2MEUtil__s_isJ2SE_0%()
    J2MEUtil__clinit()
    Return 0
    Return 0
    Return 0
End Function
Function J2MEUtil__s_isHTML_0%()
    J2MEUtil__clinit()
    Return 0
    Return 0
    Return 0
End Function

