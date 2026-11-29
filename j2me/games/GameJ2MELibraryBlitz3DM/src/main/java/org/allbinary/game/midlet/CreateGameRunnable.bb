; jpackage org.allbinary.game.midlet
; jclass CreateGameRunnable extends Object implements Runnable
; jfield CreateGameRunnable logUtil commonStrings demoGameMidlet hashtable startGameMidletEvent
Global CreateGameRunnable__sinit% = 0
Function CreateGameRunnable__clinit%()
    If (CreateGameRunnable__sinit <> 0) Then
        Return 0
    EndIf
    CreateGameRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CreateGameRunnable__initFields%(this%)
    CreateGameRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateGameRunnable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CreateGameRunnable__init_2%(this%, p_demoGameMidlet%, p_hashtable%)
    Local l_demoGameMidlet%, l_hashtable%
    l_demoGameMidlet = p_demoGameMidlet
    l_hashtable = p_hashtable
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreateGameRunnable__initFields(this)
    CreateGameRunnable__uset_demoGameMidlet(this, l_demoGameMidlet)
    CreateGameRunnable__uset_hashtable(this, l_hashtable)
    CreateGameRunnable__uset_startGameMidletEvent(this, DemoGameMidletEvent__new_2(this, jgetf_START_GAME(DemoGameMidletStateFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CreateGameRunnable__new_2%(p_demoGameMidlet%, p_hashtable%)
    Local this%
    CreateGameRunnable__clinit()
    this = jnew(jcid_CreateGameRunnable, jsize_CreateGameRunnable)
    CreateGameRunnable__init_2(this, p_demoGameMidlet, p_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CreateGameRunnable__m_run_0%(this%)
    Local l_progressCanvas%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(CreateGameRunnable__uget_logUtil(this), jgetf_START_RUNNABLE(CreateGameRunnable__uget_commonStrings(this)), this, jgetf_RUN(CreateGameRunnable__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_commandAction_2__hUO(CreateGameRunnable__uget_demoGameMidlet(this), jgetf_SET_DISPLAYABLE(MyCommandsFactory__s_getInstance_0()), l_progressCanvas)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_stopGameCanvasRunnableInterface_0(CreateGameRunnable__uget_demoGameMidlet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setGameCanvasRunnableInterface_1__hU(CreateGameRunnable__uget_demoGameMidlet(this), jm_createGameCanvasRunnableInterface_0(CreateGameRunnable__uget_demoGameMidlet(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setLoadStateHashtable_1__hO(jm_getGameCanvasRunnableInterface_0(CreateGameRunnable__uget_demoGameMidlet(this)), CreateGameRunnable__uget_hashtable(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_startGameCanvasRunnableInterface_0(CreateGameRunnable__uget_demoGameMidlet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO(DemoGameMidletEventHandler__s_getInstance_0(), CreateGameRunnable__uget_startGameMidletEvent(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(CreateGameRunnable__uget_logUtil(this), jgetf_END_RUNNABLE(CreateGameRunnable__uget_commonStrings(this)), this, jgetf_RUN(CreateGameRunnable__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(CreateGameRunnable__uget_logUtil(this), jgetf_EXCEPTION(CreateGameRunnable__uget_commonStrings(this)), this, jgetf_RUN(CreateGameRunnable__uget_commonStrings(this)), l_e)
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

