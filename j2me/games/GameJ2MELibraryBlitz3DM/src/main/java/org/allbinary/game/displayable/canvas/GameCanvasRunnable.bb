; jpackage org.allbinary.game.displayable.canvas
; jclass GameCanvasRunnable extends GameRunnable
; jfield GameCanvasRunnable logUtil gameTickDisplayInfoSingleton allBinaryGameCanvas gameTickTimeDelayHelper
Global GameCanvasRunnable__sinit% = 0
Function GameCanvasRunnable__clinit%()
    If (GameCanvasRunnable__sinit <> 0) Then
        Return 0
    EndIf
    GameCanvasRunnable__sinit = 1
    GameRunnable__clinit()
    Return 0
    Return 0
End Function
Function GameCanvasRunnable__initFields%(this%)
    GameCanvasRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCanvasRunnable__uset_gameTickDisplayInfoSingleton(this, GameTickDisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCanvasRunnable__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameCanvasRunnable__init_1%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    GameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCanvasRunnable__initFields(this)
    GameCanvasRunnable__uset_allBinaryGameCanvas(this, l_allBinaryGameCanvas)
    Return 0
    Return 0
End Function
Function GameCanvasRunnable__new_1%(p_allBinaryGameCanvas%)
    Local this%
    GameCanvasRunnable__clinit()
    this = jnew(jcid_GameCanvasRunnable, jsize_GameCanvasRunnable)
    GameCanvasRunnable__init_1(this, p_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameCanvasRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_setStartTime_1__hL(jm_getLoopTimeHelperP_0(GameCanvasRunnable__uget_allBinaryGameCanvas(this)), jm_setStartTime_0(GameCanvasRunnable__uget_gameTickTimeDelayHelper(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_0(GameCanvasRunnable__uget_gameTickDisplayInfoSingleton(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_processGame_0(GameCanvasRunnable__uget_allBinaryGameCanvas(this))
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
        jm_put_4__hSOSU(GameCanvasRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
Function GameCanvasRunnable__m_processLoopSleep_0%(this%)
    jm_processLoopSleep_0(GameCanvasRunnable__uget_allBinaryGameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

