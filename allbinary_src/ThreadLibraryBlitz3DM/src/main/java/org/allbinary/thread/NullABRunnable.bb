; jpackage org.allbinary.thread
; jclass NullABRunnable extends ABRunnable
Global NullABRunnable__sinit% = 0
Global NullABRunnable__sv_instance% = 0
Function NullABRunnable__sget_instance%()
    NullABRunnable__clinit()
    Return NullABRunnable__sv_instance
    Return 0
End Function
Function NullABRunnable__sset_instance%(v%)
    NullABRunnable__clinit()
    NullABRunnable__sv_instance = v
    Return v
    Return 0
End Function
Function NullABRunnable__clinit%()
    If (NullABRunnable__sinit <> 0) Then
        Return 0
    EndIf
    NullABRunnable__sinit = 1
    ABRunnable__clinit()
    NullABRunnable__sv_instance = NullABRunnable__new_0()
    Return 0
    Return 0
End Function
Function NullABRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullABRunnable__init_0%(this%)
    ABRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullABRunnable__initFields(this)
    Return 0
End Function
Function NullABRunnable__new_0%()
    Local this%
    NullABRunnable__clinit()
    this = jnew(jcid_NullABRunnable, jsize_NullABRunnable)
    NullABRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullABRunnable__s_getInstance_0%()
    NullABRunnable__clinit()
    Return NullABRunnable__sget_instance()
    Return 0
    Return 0
End Function
Function NullABRunnable__m_isRunning_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

