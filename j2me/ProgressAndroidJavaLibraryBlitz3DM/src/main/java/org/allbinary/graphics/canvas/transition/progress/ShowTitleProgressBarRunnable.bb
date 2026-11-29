; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass ShowTitleProgressBarRunnable extends ProgressRunnable
; jfield ShowTitleProgressBarRunnable logUtil FADE_IN_HALF
Global ShowTitleProgressBarRunnable__sinit% = 0
Function ShowTitleProgressBarRunnable__clinit%()
    If (ShowTitleProgressBarRunnable__sinit <> 0) Then
        Return 0
    EndIf
    ShowTitleProgressBarRunnable__sinit = 1
    ProgressRunnable__clinit()
    Return 0
    Return 0
End Function
Function ShowTitleProgressBarRunnable__initFields%(this%)
    Local jt_0%, jt_1%
    ShowTitleProgressBarRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, jgetf_FADE_IN_TO_HALF_ALPHA(TransistionTypes__s_getInstance_0()))
    jr_aput(jt_0, 1, jgetf_FADE_IN_FROM_HALF_ALPHA(TransistionTypes__s_getInstance_0()))
    ShowTitleProgressBarRunnable__uset_FADE_IN_HALF(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShowTitleProgressBarRunnable__init_2%(this%, p_midletActivity%, p_progressCanvas%)
    Local l_midletActivity%, l_progressCanvas%
    l_midletActivity = p_midletActivity
    l_progressCanvas = p_progressCanvas
    ProgressRunnable__init_2(this, l_midletActivity, l_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShowTitleProgressBarRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function ShowTitleProgressBarRunnable__new_2%(p_midletActivity%, p_progressCanvas%)
    Local this%
    ShowTitleProgressBarRunnable__clinit()
    this = jnew(jcid_ShowTitleProgressBarRunnable, jsize_ShowTitleProgressBarRunnable)
    ShowTitleProgressBarRunnable__init_2(this, p_midletActivity, p_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShowTitleProgressBarRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_onShowProgress_2__hZA(ShowTitleProgressBarRunnable__uget_midletActivity(this), 0, ShowTitleProgressBarRunnable__uget_FADE_IN_HALF(this))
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
        jm_put_4__hSOSU(ShowTitleProgressBarRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

