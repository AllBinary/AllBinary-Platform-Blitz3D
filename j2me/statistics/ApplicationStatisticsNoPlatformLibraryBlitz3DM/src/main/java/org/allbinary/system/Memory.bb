; jpackage org.allbinary.system
; jclass Memory extends Object
Global Memory__sinit% = 0
Function Memory__clinit%()
    If (Memory__sinit <> 0) Then
        Return 0
    EndIf
    Memory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Memory__initFields%(this%)
    Return 0
    Return 0
End Function
Function Memory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Memory__initFields(this)
    Return 0
End Function
Function Memory__new_0%()
    Local this%
    Memory__clinit()
    this = jnew(jcid_Memory, jsize_Memory)
    Memory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Memory__s_getInfo_0%()
    Memory__clinit()
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

