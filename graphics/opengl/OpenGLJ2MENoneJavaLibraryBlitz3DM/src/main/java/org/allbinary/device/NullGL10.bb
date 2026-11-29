; jpackage org.allbinary.device
; jclass NullGL10 extends Object implements GL10
Global NullGL10__sinit% = 0
Global NullGL10__sv_NULL_GL10% = 0
Function NullGL10__sget_NULL_GL10%()
    NullGL10__clinit()
    Return NullGL10__sv_NULL_GL10
    Return 0
End Function
Function NullGL10__sset_NULL_GL10%(v%)
    NullGL10__clinit()
    NullGL10__sv_NULL_GL10 = v
    Return v
    Return 0
End Function
Function NullGL10__clinit%()
    If (NullGL10__sinit <> 0) Then
        Return 0
    EndIf
    NullGL10__sinit = 1
    Object__clinit()
    NullGL10__sv_NULL_GL10 = NullGL10__new_0()
    Return 0
    Return 0
End Function
Function NullGL10__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullGL10__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullGL10__initFields(this)
    Return 0
End Function
Function NullGL10__new_0%()
    Local this%
    NullGL10__clinit()
    this = jnew(jcid_NullGL10, jsize_NullGL10)
    NullGL10__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

