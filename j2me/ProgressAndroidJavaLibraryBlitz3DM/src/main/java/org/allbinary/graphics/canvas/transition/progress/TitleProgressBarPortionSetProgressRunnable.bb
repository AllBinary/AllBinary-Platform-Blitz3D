; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass TitleProgressBarPortionSetProgressRunnable extends ProgressRunnable
; jfield TitleProgressBarPortionSetProgressRunnable logUtil
Global TitleProgressBarPortionSetProgressRunnable__sinit% = 0
Function TitleProgressBarPortionSetProgressRunnable__clinit%()
    If (TitleProgressBarPortionSetProgressRunnable__sinit <> 0) Then
        Return 0
    EndIf
    TitleProgressBarPortionSetProgressRunnable__sinit = 1
    ProgressRunnable__clinit()
    Return 0
    Return 0
End Function
Function TitleProgressBarPortionSetProgressRunnable__initFields%(this%)
    TitleProgressBarPortionSetProgressRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleProgressBarPortionSetProgressRunnable__init_2%(this%, p_midletActivity%, p_progressCanvas%)
    Local l_midletActivity%, l_progressCanvas%
    l_midletActivity = p_midletActivity
    l_progressCanvas = p_progressCanvas
    ProgressRunnable__init_2(this, l_midletActivity, l_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleProgressBarPortionSetProgressRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function TitleProgressBarPortionSetProgressRunnable__new_2%(p_midletActivity%, p_progressCanvas%)
    Local this%
    TitleProgressBarPortionSetProgressRunnable__clinit()
    this = jnew(jcid_TitleProgressBarPortionSetProgressRunnable, jsize_TitleProgressBarPortionSetProgressRunnable)
    TitleProgressBarPortionSetProgressRunnable__init_2(this, p_midletActivity, p_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleProgressBarPortionSetProgressRunnable__m_run_0%(this%)
    Local l_progressCanvas%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_progressCanvas = TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas(this)
        jm_onSetProgress_2__hIS(TitleProgressBarPortionSetProgressRunnable__uget_midletActivity(this), jr_d2i((jd((jf(jm_getValue_0(TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas(this))) + jf(jd((jf(jm_getMaxValue_0(TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas(this))) / jf(jl2d(jm_getPortion_0(l_progressCanvas)))))))))), jm_getText_0(TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas(this)))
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
        jm_put_4__hSOSU(TitleProgressBarPortionSetProgressRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

