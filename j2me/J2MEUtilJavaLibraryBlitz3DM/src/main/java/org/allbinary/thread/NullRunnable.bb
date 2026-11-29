; jpackage org.allbinary.thread
; jclass NullRunnable extends ARunnable
Global NullRunnable__sinit% = 0
Global NullRunnable__sv_instance% = 0
Function NullRunnable__sget_instance%()
    NullRunnable__clinit()
    Return NullRunnable__sv_instance
    Return 0
End Function
Function NullRunnable__sset_instance%(v%)
    NullRunnable__clinit()
    NullRunnable__sv_instance = v
    Return v
    Return 0
End Function
Function NullRunnable__clinit%()
    If (NullRunnable__sinit <> 0) Then
        Return 0
    EndIf
    NullRunnable__sinit = 1
    ARunnable__clinit()
    NullRunnable__sv_instance = NullRunnable__new_0()
    Return 0
    Return 0
End Function
Function NullRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRunnable__s_getInstance_0%()
    NullRunnable__clinit()
    Return NullRunnable__sget_instance()
    Return 0
    Return 0
End Function
Function NullRunnable__init_0%(this%)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function NullRunnable__new_0%()
    Local this%
    NullRunnable__clinit()
    this = jnew(jcid_NullRunnable, jsize_NullRunnable)
    NullRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

