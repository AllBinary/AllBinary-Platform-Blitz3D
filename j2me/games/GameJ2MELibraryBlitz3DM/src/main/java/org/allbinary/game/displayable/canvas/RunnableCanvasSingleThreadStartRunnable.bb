; jpackage org.allbinary.game.displayable.canvas
; jclass RunnableCanvasSingleThreadStartRunnable extends GameRunnable
; jfield RunnableCanvasSingleThreadStartRunnable logUtil runnableCanvas
Global RunnableCanvasSingleThreadStartRunnable__sinit% = 0
Function RunnableCanvasSingleThreadStartRunnable__clinit%()
    If (RunnableCanvasSingleThreadStartRunnable__sinit <> 0) Then
        Return 0
    EndIf
    RunnableCanvasSingleThreadStartRunnable__sinit = 1
    GameRunnable__clinit()
    Return 0
    Return 0
End Function
Function RunnableCanvasSingleThreadStartRunnable__initFields%(this%)
    RunnableCanvasSingleThreadStartRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvasSingleThreadStartRunnable__init_1%(this%, p_demoCanvas%)
    Local l_demoCanvas%
    l_demoCanvas = p_demoCanvas
    GameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvasSingleThreadStartRunnable__initFields(this)
    RunnableCanvasSingleThreadStartRunnable__uset_runnableCanvas(this, l_demoCanvas)
    Return 0
    Return 0
End Function
Function RunnableCanvasSingleThreadStartRunnable__new_1%(p_demoCanvas%)
    Local this%
    RunnableCanvasSingleThreadStartRunnable__clinit()
    this = jnew(jcid_RunnableCanvasSingleThreadStartRunnable, jsize_RunnableCanvasSingleThreadStartRunnable)
    RunnableCanvasSingleThreadStartRunnable__init_1(this, p_demoCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RunnableCanvasSingleThreadStartRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_run_0(RunnableCanvasSingleThreadStartRunnable__uget_runnableCanvas(this))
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
        jm_put_4__hSOSU(RunnableCanvasSingleThreadStartRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
Function RunnableCanvasSingleThreadStartRunnable__m_processLoopSleep_0%(this%)
    jm_processLoopSleep_0(RunnableCanvasSingleThreadStartRunnable__uget_runnableCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

