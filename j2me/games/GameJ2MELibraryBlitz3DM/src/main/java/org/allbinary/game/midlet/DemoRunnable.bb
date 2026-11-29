; jpackage org.allbinary.game.midlet
; jclass DemoRunnable extends Object implements Runnable
; jfield DemoRunnable logUtil commonStrings demoGameMidlet startDemoGameMidletEvent
Global DemoRunnable__sinit% = 0
Function DemoRunnable__clinit%()
    If (DemoRunnable__sinit <> 0) Then
        Return 0
    EndIf
    DemoRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DemoRunnable__initFields%(this%)
    DemoRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoRunnable__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoRunnable__init_1%(this%, p_demoGameMidlet%)
    Local l_demoGameMidlet%
    l_demoGameMidlet = p_demoGameMidlet
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoRunnable__initFields(this)
    DemoRunnable__uset_demoGameMidlet(this, l_demoGameMidlet)
    DemoRunnable__uset_startDemoGameMidletEvent(this, DemoGameMidletEvent__new_2(DemoRunnable__uget_demoGameMidlet(this), jgetf_START_DEMO(DemoGameMidletStateFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoRunnable__new_1%(p_demoGameMidlet%)
    Local this%
    DemoRunnable__clinit()
    this = jnew(jcid_DemoRunnable, jsize_DemoRunnable)
    DemoRunnable__init_1(this, p_demoGameMidlet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoRunnable__m_run_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(DemoRunnable__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jr_str(jls_e9d93c890ecb8ce8))), this, jgetf_RUN(DemoRunnable__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_commandAction_2__hUU(DemoRunnable__uget_demoGameMidlet(this), jgetf_SET_DISPLAYABLE(MyCommandsFactory__s_getInstance_0()), ProgressCanvasFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setGameCanvasRunnableInterface_1__hU(DemoRunnable__uget_demoGameMidlet(this), jm_createDemoGameCanvasRunnableInterface_0(DemoRunnable__uget_demoGameMidlet(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_demoSetup_0(DemoRunnable__uget_demoGameMidlet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO(DemoGameMidletEventHandler__s_getInstance_0(), DemoRunnable__uget_startDemoGameMidletEvent(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_startGameCanvasRunnableInterface_0(DemoRunnable__uget_demoGameMidlet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_postDemoSetup_0(DemoRunnable__uget_demoGameMidlet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(DemoRunnable__uget_logUtil(this), jgetf_END_RUNNABLE(DemoRunnable__uget_commonStrings(this)), this, jgetf_RUN(DemoRunnable__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(DemoRunnable__uget_logUtil(this), jgetf_EXCEPTION(DemoRunnable__uget_commonStrings(this)), this, jgetf_RUN(DemoRunnable__uget_commonStrings(this)), l_e)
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
; jstr jls_e9d93c890ecb8ce8 "GameCanvasRunnableInterface"

