; jpackage org.allbinary.game.displayable.canvas
; jclass DemoGameRunnable extends GameRunnable
; jfield DemoGameRunnable logUtil demoCanvas gameTickTimeDelayHelper
Global DemoGameRunnable__sinit% = 0
Function DemoGameRunnable__clinit%()
    If (DemoGameRunnable__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameRunnable__sinit = 1
    GameRunnable__clinit()
    Return 0
    Return 0
End Function
Function DemoGameRunnable__initFields%(this%)
    DemoGameRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameRunnable__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameRunnable__init_1%(this%, p_demoCanvas%)
    Local l_demoCanvas%
    l_demoCanvas = p_demoCanvas
    GameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameRunnable__initFields(this)
    DemoGameRunnable__uset_demoCanvas(this, l_demoCanvas)
    Return 0
    Return 0
End Function
Function DemoGameRunnable__new_1%(p_demoCanvas%)
    Local this%
    DemoGameRunnable__clinit()
    this = jnew(jcid_DemoGameRunnable, jsize_DemoGameRunnable)
    DemoGameRunnable__init_1(this, p_demoCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoGameRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_setStartTime_1__hL(jm_getLoopTimeHelperP_0(DemoGameRunnable__uget_demoCanvas(this)), jm_setStartTime_0(DemoGameRunnable__uget_gameTickTimeDelayHelper(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_processGame_0(DemoGameRunnable__uget_demoCanvas(this))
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(DemoGameRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
Function DemoGameRunnable__m_processLoopSleep_0%(this%)
    jm_processLoopSleep_0(DemoGameRunnable__uget_demoCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

