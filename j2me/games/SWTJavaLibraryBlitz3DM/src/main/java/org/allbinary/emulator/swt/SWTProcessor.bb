; jpackage org.allbinary.emulator.swt
; jclass SWTProcessor extends Object
; jfield SWTProcessor runnable
Global SWTProcessor__sinit% = 0
Global SWTProcessor__sv_instance% = 0
Function SWTProcessor__sget_instance%()
    SWTProcessor__clinit()
    Return SWTProcessor__sv_instance
    Return 0
End Function
Function SWTProcessor__sset_instance%(v%)
    SWTProcessor__clinit()
    SWTProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function SWTProcessor__clinit%()
    If (SWTProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SWTProcessor__sinit = 1
    Object__clinit()
    SWTProcessor__sv_instance = SWTProcessor__new_0()
    Return 0
    Return 0
End Function
Function SWTProcessor__initFields%(this%)
    SWTProcessor__uset_runnable(this, NullRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SWTProcessor__s_getInstance_0%()
    SWTProcessor__clinit()
    Return SWTProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function SWTProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SWTProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SWTProcessor__new_0%()
    Local this%
    SWTProcessor__clinit()
    this = jnew(jcid_SWTProcessor, jsize_SWTProcessor)
    SWTProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SWTProcessor__m_process_1__pO%(this%, p_display%)
    Local l_display%
    l_display = p_display
    jm_sleep_0(l_display)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

