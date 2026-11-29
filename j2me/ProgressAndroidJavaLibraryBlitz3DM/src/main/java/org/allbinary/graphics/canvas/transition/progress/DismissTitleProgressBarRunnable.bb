; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass DismissTitleProgressBarRunnable extends ProgressRunnable
; jfield DismissTitleProgressBarRunnable logUtil ZOOM_OUT_AND_IN
Global DismissTitleProgressBarRunnable__sinit% = 0
Function DismissTitleProgressBarRunnable__clinit%()
    If (DismissTitleProgressBarRunnable__sinit <> 0) Then
        Return 0
    EndIf
    DismissTitleProgressBarRunnable__sinit = 1
    ProgressRunnable__clinit()
    Return 0
    Return 0
End Function
Function DismissTitleProgressBarRunnable__initFields%(this%)
    Local jt_0%, jt_1%
    DismissTitleProgressBarRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, jgetf_ZOOM_OUT(TransistionTypes__s_getInstance_0()))
    jr_aput(jt_0, 1, jgetf_ZOOM_IN(TransistionTypes__s_getInstance_0()))
    DismissTitleProgressBarRunnable__uset_ZOOM_OUT_AND_IN(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DismissTitleProgressBarRunnable__init_2%(this%, p_midletActivity%, p_progressCanvas%)
    Local l_midletActivity%, l_progressCanvas%
    l_midletActivity = p_midletActivity
    l_progressCanvas = p_progressCanvas
    ProgressRunnable__init_2(this, l_midletActivity, l_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DismissTitleProgressBarRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function DismissTitleProgressBarRunnable__new_2%(p_midletActivity%, p_progressCanvas%)
    Local this%
    DismissTitleProgressBarRunnable__clinit()
    this = jnew(jcid_DismissTitleProgressBarRunnable, jsize_DismissTitleProgressBarRunnable)
    DismissTitleProgressBarRunnable__init_2(this, p_midletActivity, p_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DismissTitleProgressBarRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_onDismissProgress_1__hA(DismissTitleProgressBarRunnable__uget_midletActivity(this), DismissTitleProgressBarRunnable__uget_ZOOM_OUT_AND_IN(this))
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
        jm_put_4__hSOSU(DismissTitleProgressBarRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

