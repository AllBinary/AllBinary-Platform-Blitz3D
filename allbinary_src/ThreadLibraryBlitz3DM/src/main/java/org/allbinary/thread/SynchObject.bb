; jpackage org.allbinary.thread
; jclass SynchObject extends Object
Global SynchObject__sinit% = 0
Function SynchObject__clinit%()
    If (SynchObject__sinit <> 0) Then
        Return 0
    EndIf
    SynchObject__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SynchObject__initFields%(this%)
    Return 0
    Return 0
End Function
Function SynchObject__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SynchObject__initFields(this)
    Return 0
End Function
Function SynchObject__new_0%()
    Local this%
    SynchObject__clinit()
    this = jnew(jcid_SynchObject, jsize_SynchObject)
    SynchObject__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

