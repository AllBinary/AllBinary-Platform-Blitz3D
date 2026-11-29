; jpackage org.allbinary.util
; jclass ABHashMap extends HashMap
Global ABHashMap__sinit% = 0
Function ABHashMap__clinit%()
    If (ABHashMap__sinit <> 0) Then
        Return 0
    EndIf
    ABHashMap__sinit = 1
    HashMap__clinit()
    Return 0
    Return 0
End Function
Function ABHashMap__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABHashMap__init_0%(this%)
    HashMap__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABHashMap__initFields(this)
    Return 0
End Function
Function ABHashMap__new_0%()
    Local this%
    ABHashMap__clinit()
    this = jnew(jcid_ABHashMap, jsize_ABHashMap)
    ABHashMap__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

