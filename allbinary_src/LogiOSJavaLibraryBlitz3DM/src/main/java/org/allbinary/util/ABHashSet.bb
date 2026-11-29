; jpackage org.allbinary.util
; jclass ABHashSet extends HashSet
Global ABHashSet__sinit% = 0
Function ABHashSet__clinit%()
    If (ABHashSet__sinit <> 0) Then
        Return 0
    EndIf
    ABHashSet__sinit = 1
    HashSet__clinit()
    Return 0
    Return 0
End Function
Function ABHashSet__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABHashSet__init_0%(this%)
    HashSet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABHashSet__initFields(this)
    Return 0
End Function
Function ABHashSet__new_0%()
    Local this%
    ABHashSet__clinit()
    this = jnew(jcid_ABHashSet, jsize_ABHashSet)
    ABHashSet__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

