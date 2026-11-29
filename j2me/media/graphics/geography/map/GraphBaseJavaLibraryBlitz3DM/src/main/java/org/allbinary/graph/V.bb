; jpackage org.allbinary.graph
; jclass V extends Object
Global V__sinit% = 0
Function V__clinit%()
    If (V__sinit <> 0) Then
        Return 0
    EndIf
    V__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function V__initFields%(this%)
    Return 0
    Return 0
End Function
Function V__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return V__initFields(this)
    Return 0
End Function
Function V__new_0%()
    Local this%
    V__clinit()
    this = jnew(jcid_V, jsize_V)
    V__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function V__m_getId_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

