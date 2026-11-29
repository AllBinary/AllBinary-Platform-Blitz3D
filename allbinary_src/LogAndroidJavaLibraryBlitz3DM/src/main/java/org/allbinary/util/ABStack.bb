; jpackage org.allbinary.util
; jclass ABStack extends Stack
Global ABStack__sinit% = 0
Function ABStack__clinit%()
    If (ABStack__sinit <> 0) Then
        Return 0
    EndIf
    ABStack__sinit = 1
    Stack__clinit()
    Return 0
    Return 0
End Function
Function ABStack__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABStack__init_0%(this%)
    Stack__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABStack__initFields(this)
    Return 0
End Function
Function ABStack__new_0%()
    Local this%
    ABStack__clinit()
    this = jnew(jcid_ABStack, jsize_ABStack)
    ABStack__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

