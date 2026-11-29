; jpackage org.allbinary.game.displayable
; jclass RepaintRunnable extends ARunnable
; jfield RepaintRunnable canvas
Global RepaintRunnable__sinit% = 0
Function RepaintRunnable__clinit%()
    If (RepaintRunnable__sinit <> 0) Then
        Return 0
    EndIf
    RepaintRunnable__sinit = 1
    ARunnable__clinit()
    Return 0
    Return 0
End Function
Function RepaintRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function RepaintRunnable__init_1%(this%, p_canvas%)
    Local l_canvas%
    l_canvas = p_canvas
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RepaintRunnable__initFields(this)
    RepaintRunnable__uset_canvas(this, l_canvas)
    Return 0
    Return 0
End Function
Function RepaintRunnable__new_1%(p_canvas%)
    Local this%
    RepaintRunnable__clinit()
    this = jnew(jcid_RepaintRunnable, jsize_RepaintRunnable)
    RepaintRunnable__init_1(this, p_canvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RepaintRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%, l_logUtil%
    Repeat
        jm_repaint_0(RepaintRunnable__uget_canvas(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_0(DisplayInfoSingleton__s_getInstance_0())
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
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

