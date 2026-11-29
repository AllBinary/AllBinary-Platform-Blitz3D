; jpackage org.allbinary.thread
; jclass NullThread extends Object
Global NullThread__sinit% = 0
Global NullThread__sv_NULL_THREAD% = 0
Function NullThread__sget_NULL_THREAD%()
    NullThread__clinit()
    Return NullThread__sv_NULL_THREAD
    Return 0
End Function
Function NullThread__sset_NULL_THREAD%(v%)
    NullThread__clinit()
    NullThread__sv_NULL_THREAD = v
    Return v
    Return 0
End Function
Function NullThread__clinit%()
    If (NullThread__sinit <> 0) Then
        Return 0
    EndIf
    NullThread__sinit = 1
    Object__clinit()
    NullThread__sv_NULL_THREAD = Thread__new_2(NullRunnable__s_getInstance_0(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function NullThread__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullThread__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullThread__initFields(this)
    Return 0
End Function
Function NullThread__new_0%()
    Local this%
    NullThread__clinit()
    this = jnew(jcid_NullThread, jsize_NullThread)
    NullThread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

