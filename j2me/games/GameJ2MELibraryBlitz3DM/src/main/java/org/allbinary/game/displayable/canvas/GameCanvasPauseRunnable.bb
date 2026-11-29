; jpackage org.allbinary.game.displayable.canvas
; jclass GameCanvasPauseRunnable extends GameRunnable
; jfield GameCanvasPauseRunnable logUtil allBinaryGameCanvas
Global GameCanvasPauseRunnable__sinit% = 0
Function GameCanvasPauseRunnable__clinit%()
    If (GameCanvasPauseRunnable__sinit <> 0) Then
        Return 0
    EndIf
    GameCanvasPauseRunnable__sinit = 1
    GameRunnable__clinit()
    Return 0
    Return 0
End Function
Function GameCanvasPauseRunnable__initFields%(this%)
    GameCanvasPauseRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameCanvasPauseRunnable__init_1%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    GameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCanvasPauseRunnable__initFields(this)
    GameCanvasPauseRunnable__uset_allBinaryGameCanvas(this, l_allBinaryGameCanvas)
    Return 0
    Return 0
End Function
Function GameCanvasPauseRunnable__new_1%(p_allBinaryGameCanvas%)
    Local this%
    GameCanvasPauseRunnable__clinit()
    this = jnew(jcid_GameCanvasPauseRunnable, jsize_GameCanvasPauseRunnable)
    GameCanvasPauseRunnable__init_1(this, p_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameCanvasPauseRunnable__m_run_0%(this%)
    Return 0
    Return 0
End Function
Function GameCanvasPauseRunnable__m_processLoopSleep_0%(this%)
    Local l_features%, l_isOpenGL%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isOpenGL = jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isOpenGL <> 0) Then
            jm_processSleep_0(GameCanvasPauseRunnable__uget_allBinaryGameCanvas(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(GameCanvasPauseRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

