; jpackage org.allbinary.logic.io
; jclass AbDataInputStream extends DataInputStream
Global AbDataInputStream__sinit% = 0
Function AbDataInputStream__clinit%()
    If (AbDataInputStream__sinit <> 0) Then
        Return 0
    EndIf
    AbDataInputStream__sinit = 1
    DataInputStream__clinit()
    Return 0
    Return 0
End Function
Function AbDataInputStream__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbDataInputStream__init_1%(this%, p_out%)
    Local l_out%
    l_out = p_out
    DataInputStream__init_1(this, l_out)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDataInputStream__initFields(this)
    Return 0
    Return 0
End Function
Function AbDataInputStream__new_1%(p_out%)
    Local this%
    AbDataInputStream__clinit()
    this = jnew(jcid_AbDataInputStream, jsize_AbDataInputStream)
    AbDataInputStream__init_1(this, p_out)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

