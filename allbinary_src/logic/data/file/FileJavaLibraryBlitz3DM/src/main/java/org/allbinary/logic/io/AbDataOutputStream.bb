; jpackage org.allbinary.logic.io
; jclass AbDataOutputStream extends DataOutputStream
Global AbDataOutputStream__sinit% = 0
Function AbDataOutputStream__clinit%()
    If (AbDataOutputStream__sinit <> 0) Then
        Return 0
    EndIf
    AbDataOutputStream__sinit = 1
    DataOutputStream__clinit()
    Return 0
    Return 0
End Function
Function AbDataOutputStream__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbDataOutputStream__init_1%(this%, p_out%)
    Local l_out%
    l_out = p_out
    DataOutputStream__init_1(this, l_out)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDataOutputStream__initFields(this)
    Return 0
    Return 0
End Function
Function AbDataOutputStream__new_1%(p_out%)
    Local this%
    AbDataOutputStream__clinit()
    this = jnew(jcid_AbDataOutputStream, jsize_AbDataOutputStream)
    AbDataOutputStream__init_1(this, p_out)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

