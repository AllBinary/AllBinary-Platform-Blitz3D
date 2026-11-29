; jpackage org.allbinary.emulator.swt
; jclass SWTRunnableProcessor extends SWTProcessor
Global SWTRunnableProcessor__sinit% = 0
Global SWTRunnableProcessor__sv_instanceR% = 0
Function SWTRunnableProcessor__sget_instanceR%()
    SWTRunnableProcessor__clinit()
    Return SWTRunnableProcessor__sv_instanceR
    Return 0
End Function
Function SWTRunnableProcessor__sset_instanceR%(v%)
    SWTRunnableProcessor__clinit()
    SWTRunnableProcessor__sv_instanceR = v
    Return v
    Return 0
End Function
Function SWTRunnableProcessor__clinit%()
    If (SWTRunnableProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SWTRunnableProcessor__sinit = 1
    SWTProcessor__clinit()
    SWTRunnableProcessor__sv_instanceR = SWTRunnableProcessor__new_0()
    Return 0
    Return 0
End Function
Function SWTRunnableProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SWTRunnableProcessor__s_getInstance_0%()
    SWTRunnableProcessor__clinit()
    Return SWTRunnableProcessor__sget_instanceR()
    Return 0
    Return 0
End Function
Function SWTRunnableProcessor__init_0%(this%)
    SWTProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SWTRunnableProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SWTRunnableProcessor__new_0%()
    Local this%
    SWTRunnableProcessor__clinit()
    this = jnew(jcid_SWTRunnableProcessor, jsize_SWTRunnableProcessor)
    SWTRunnableProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SWTRunnableProcessor__m_process_1__pO%(this%, p_display%)
    Local l_display%
    l_display = p_display
    jm_run_0(SWTRunnableProcessor__uget_runnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

