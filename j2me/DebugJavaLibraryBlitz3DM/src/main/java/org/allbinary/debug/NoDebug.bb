; jpackage org.allbinary.debug
; jclass NoDebug extends Object implements DebugInterface
Global NoDebug__sinit% = 0
Global NoDebug__sv_SINGLETON% = 0
Function NoDebug__sget_SINGLETON%()
    NoDebug__clinit()
    Return NoDebug__sv_SINGLETON
    Return 0
End Function
Function NoDebug__sset_SINGLETON%(v%)
    NoDebug__clinit()
    NoDebug__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NoDebug__clinit%()
    If (NoDebug__sinit <> 0) Then
        Return 0
    EndIf
    NoDebug__sinit = 1
    Object__clinit()
    NoDebug__sv_SINGLETON = NoDebug__new_0()
    Return 0
    Return 0
End Function
Function NoDebug__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoDebug__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoDebug__initFields(this)
    Return 0
End Function
Function NoDebug__new_0%()
    Local this%
    NoDebug__clinit()
    this = jnew(jcid_NoDebug, jsize_NoDebug)
    NoDebug__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoDebug__s_getInstance_0%()
    NoDebug__clinit()
    Return NoDebug__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NoDebug__m_start_0%(this%)
    Return 0
    Return 0
End Function
Function NoDebug__m_stop_0%(this%)
    Return 0
    Return 0
End Function
Function NoDebug__m_getMaxTime_0%(this%)
    Return 10000
    Return 0
    Return 0
End Function
Function NoDebug__m_getStartTime_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NoDebug__m_isRunning_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

