; jpackage java.lang
; jclass Deprecated extends Object
Global Deprecated__sinit% = 0
Function Deprecated__clinit%()
    If (Deprecated__sinit <> 0) Then
        Return 0
    EndIf
    Deprecated__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Deprecated__initFields%(this%)
    Return 0
    Return 0
End Function
Function Deprecated__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Deprecated__initFields(this)
    Return 0
End Function
Function Deprecated__new_0%()
    Local this%
    Deprecated__clinit()
    this = jnew(jcid_Deprecated, jsize_Deprecated)
    Deprecated__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

