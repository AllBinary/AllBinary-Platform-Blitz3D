; jpackage org.allbinary.game.displayable.canvas
; jclass DemoGameStartupRunnable extends ABRunnable
; jfield DemoGameStartupRunnable logUtil demoCanvas
Global DemoGameStartupRunnable__sinit% = 0
Global DemoGameStartupRunnable__sv_TYPE% = 0
Function DemoGameStartupRunnable__sget_TYPE%()
    DemoGameStartupRunnable__clinit()
    Return DemoGameStartupRunnable__sv_TYPE
    Return 0
End Function
Function DemoGameStartupRunnable__sset_TYPE%(v%)
    DemoGameStartupRunnable__clinit()
    DemoGameStartupRunnable__sv_TYPE = v
    Return v
    Return 0
End Function
Function DemoGameStartupRunnable__clinit%()
    If (DemoGameStartupRunnable__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameStartupRunnable__sinit = 1
    ABRunnable__clinit()
    DemoGameStartupRunnable__sv_TYPE = 4
    Return 0
    Return 0
End Function
Function DemoGameStartupRunnable__initFields%(this%)
    DemoGameStartupRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameStartupRunnable__init_1%(this%, p_demoCanvas%)
    Local l_demoCanvas%
    l_demoCanvas = p_demoCanvas
    ABRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameStartupRunnable__initFields(this)
    DemoGameStartupRunnable__uset_demoCanvas(this, l_demoCanvas)
    Return 0
    Return 0
End Function
Function DemoGameStartupRunnable__new_1%(p_demoCanvas%)
    Local this%
    DemoGameStartupRunnable__clinit()
    this = jnew(jcid_DemoGameStartupRunnable, jsize_DemoGameStartupRunnable)
    DemoGameStartupRunnable__init_1(this, p_demoCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoGameStartupRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_setRunning_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_stopGameDemo_0(DemoGameStartupRunnable__uget_demoCanvas(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_create_0(DemoGameStartupRunnable__uget_demoCanvas(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_start_0(DemoGameStartupRunnable__uget_demoCanvas(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 0)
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
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(DemoGameStartupRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
Function DemoGameStartupRunnable__m_getType_0%(this%)
    Return DemoGameStartupRunnable__sget_TYPE()
    Return 0
    Return 0
End Function

