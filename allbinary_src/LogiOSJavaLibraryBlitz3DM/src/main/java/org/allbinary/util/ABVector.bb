; jpackage org.allbinary.util
; jclass ABVector extends Vector
Global ABVector__sinit% = 0
Function ABVector__clinit%()
    If (ABVector__sinit <> 0) Then
        Return 0
    EndIf
    ABVector__sinit = 1
    Vector__clinit()
    Return 0
    Return 0
End Function
Function ABVector__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABVector__init_0%(this%)
    Vector__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABVector__initFields(this)
    Return 0
End Function
Function ABVector__new_0%()
    Local this%
    ABVector__clinit()
    this = jnew(jcid_ABVector, jsize_ABVector)
    ABVector__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

