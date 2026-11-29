; jpackage org.allbinary
; jclass AndroidUtil extends Object
Global AndroidUtil__sinit% = 0
Function AndroidUtil__clinit%()
    If (AndroidUtil__sinit <> 0) Then
        Return 0
    EndIf
    AndroidUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidUtil__initFields(this)
    Return 0
    Return 0
End Function
Function AndroidUtil__new_0%()
    Local this%
    AndroidUtil__clinit()
    this = jnew(jcid_AndroidUtil, jsize_AndroidUtil)
    AndroidUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidUtil__s_isMemoryRestrictive_0%()
    AndroidUtil__clinit()
    Return 1
    Return 0
    Return 0
End Function
Function AndroidUtil__s_isAndroid_0%()
    AndroidUtil__clinit()
    Return 0
    Return 0
    Return 0
End Function

