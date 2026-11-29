; jpackage org.allbinary.game.displayable.canvas
; jclass CommandRunnable extends Object implements Runnable
; jfield CommandRunnable logUtil commonStrings commandFormInputProcessor command
Global CommandRunnable__sinit% = 0
Function CommandRunnable__clinit%()
    If (CommandRunnable__sinit <> 0) Then
        Return 0
    EndIf
    CommandRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CommandRunnable__initFields%(this%)
    CommandRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandRunnable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandRunnable__init_2%(this%, p_commandFormInputProcessor%, p_command%)
    Local l_commandFormInputProcessor%, l_command%
    l_commandFormInputProcessor = p_commandFormInputProcessor
    l_command = p_command
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandRunnable__initFields(this)
    CommandRunnable__uset_commandFormInputProcessor(this, l_commandFormInputProcessor)
    CommandRunnable__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function CommandRunnable__new_2%(p_commandFormInputProcessor%, p_command%)
    Local this%
    CommandRunnable__clinit()
    this = jnew(jcid_CommandRunnable, jsize_CommandRunnable)
    CommandRunnable__init_2(this, p_commandFormInputProcessor, p_command)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandRunnable__m_run_0%(this%)
    Local l_canvas%, l_commandListener%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(CommandRunnable__uget_logUtil(this), jgetf_START_RUNNABLE(CommandRunnable__uget_commonStrings(this)), this, jgetf_RUN(CommandRunnable__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_canvas = jm_getCanvas_0(CommandRunnable__uget_commandFormInputProcessor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_commandListener = jm_getCustomCommandListener_0(l_canvas)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_commandAction_2__hOO(l_commandListener, CommandRunnable__uget_command(this), l_canvas)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(CommandRunnable__uget_logUtil(this), jgetf_END_RUNNABLE(CommandRunnable__uget_commonStrings(this)), this, jgetf_RUN(CommandRunnable__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(CommandRunnable__uget_logUtil(this), jgetf_EXCEPTION(CommandRunnable__uget_commonStrings(this)), this, jgetf_RUN(CommandRunnable__uget_commonStrings(this)), l_e)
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

