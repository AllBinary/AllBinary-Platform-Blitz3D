; jpackage org.allbinary.midlet
; jclass ExitRunnable extends Object implements Runnable
; jfield ExitRunnable logUtil commonStrings midlet processor isProgress
Global ExitRunnable__sinit% = 0
Function ExitRunnable__clinit%()
    If (ExitRunnable__sinit <> 0) Then
        Return 0
    EndIf
    ExitRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ExitRunnable__initFields%(this%)
    ExitRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExitRunnable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ExitRunnable__init_3%(this%, p_midlet%, p_processor%, p_isProgress%)
    Local l_midlet%, l_processor%, l_isProgress%
    l_midlet = p_midlet
    l_processor = p_processor
    l_isProgress = p_isProgress
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExitRunnable__initFields(this)
    ExitRunnable__uset_midlet(this, l_midlet)
    ExitRunnable__uset_isProgress(this, l_isProgress)
    ExitRunnable__uset_processor(this, l_processor)
    Return 0
    Return 0
End Function
Function ExitRunnable__new_3%(p_midlet%, p_processor%, p_isProgress%)
    Local this%
    ExitRunnable__clinit()
    this = jnew(jcid_ExitRunnable, jsize_ExitRunnable)
    ExitRunnable__init_3(this, p_midlet, p_processor, p_isProgress)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ExitRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, jt_1%, l_e2%
    Repeat
        jm_putF_3__hSOS(ExitRunnable__uget_logUtil(this), jgetf_START_RUNNABLE(ExitRunnable__uget_commonStrings(this)), this, jgetf_RUN(ExitRunnable__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_destroyAppInRunnable_2__hZZ(ExitRunnable__uget_midlet(this), 0, ExitRunnable__uget_isProgress(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setDisplay_1__hU(ExitRunnable__uget_midlet(this), NullCanvas__sget_NULL_CANVAS())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_notifyDestroyed_0(ExitRunnable__uget_midlet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ExitRunnable__uget_logUtil(this), jgetf_END_RUNNABLE(ExitRunnable__uget_commonStrings(this)), this, jgetf_RUN(ExitRunnable__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_0(ExitRunnable__uget_processor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ExitRunnable__uget_logUtil(this), jgetf_EXCEPTION(ExitRunnable__uget_commonStrings(this)), this, jgetf_RUN(ExitRunnable__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Repeat
            jm_process_0(ExitRunnable__uget_processor(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e2 = jexc
            jexc = 0
            jm_put_4__hSOSU(ExitRunnable__uget_logUtil(this), jgetf_EXCEPTION(ExitRunnable__uget_commonStrings(this)), this, jgetf_RUN(ExitRunnable__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

