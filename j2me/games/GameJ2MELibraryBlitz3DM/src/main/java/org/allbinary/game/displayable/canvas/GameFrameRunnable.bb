; jpackage org.allbinary.game.displayable.canvas
; jclass GameFrameRunnable extends GameRunnable
; jfield GameFrameRunnable logUtil gameTickDisplayInfoSingleton allBinaryGameCanvas gameTickTimeDelayHelper
Global GameFrameRunnable__sinit% = 0
Function GameFrameRunnable__clinit%()
    If (GameFrameRunnable__sinit <> 0) Then
        Return 0
    EndIf
    GameFrameRunnable__sinit = 1
    GameRunnable__clinit()
    Return 0
    Return 0
End Function
Function GameFrameRunnable__initFields%(this%)
    GameFrameRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFrameRunnable__uset_gameTickDisplayInfoSingleton(this, GameTickDisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFrameRunnable__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFrameRunnable__init_1%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    GameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFrameRunnable__initFields(this)
    GameFrameRunnable__uset_allBinaryGameCanvas(this, l_allBinaryGameCanvas)
    Return 0
    Return 0
End Function
Function GameFrameRunnable__new_1%(p_allBinaryGameCanvas%)
    Local this%
    GameFrameRunnable__clinit()
    this = jnew(jcid_GameFrameRunnable, jsize_GameFrameRunnable)
    GameFrameRunnable__init_1(this, p_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFrameRunnable__m_run_0%(this%)
    Local l_allBinaryGameCanvas%, jt_0%, jt_1%, l_e%, l_commonStrings%
    Repeat
        l_allBinaryGameCanvas = GameFrameRunnable__uget_allBinaryGameCanvas(this)
        jm_setStartTime_1__hL(jm_getLoopTimeHelperP_0(l_allBinaryGameCanvas), jm_setStartTime_0(GameFrameRunnable__uget_gameTickTimeDelayHelper(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_0(GameFrameRunnable__uget_gameTickDisplayInfoSingleton(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_processGame_0(l_allBinaryGameCanvas)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_isRunning_0(l_allBinaryGameCanvas) = 0)
        If Not jt_0 Then
            jt_0 = (jm_isPaused_0(l_allBinaryGameCanvas) <> 0)
        EndIf
        If jt_0 Then
            jm_notifyDonePainting_0(l_allBinaryGameCanvas)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameFrameRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

