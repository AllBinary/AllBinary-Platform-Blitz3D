; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass TitleProgressBarSetProgressRunnable extends ProgressRunnable
; jfield TitleProgressBarSetProgressRunnable logUtil
Global TitleProgressBarSetProgressRunnable__sinit% = 0
Function TitleProgressBarSetProgressRunnable__clinit%()
    If (TitleProgressBarSetProgressRunnable__sinit <> 0) Then
        Return 0
    EndIf
    TitleProgressBarSetProgressRunnable__sinit = 1
    ProgressRunnable__clinit()
    Return 0
    Return 0
End Function
Function TitleProgressBarSetProgressRunnable__initFields%(this%)
    TitleProgressBarSetProgressRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleProgressBarSetProgressRunnable__init_2%(this%, p_midletActivity%, p_progressCanvas%)
    Local l_midletActivity%, l_progressCanvas%
    l_midletActivity = p_midletActivity
    l_progressCanvas = p_progressCanvas
    ProgressRunnable__init_2(this, l_midletActivity, l_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleProgressBarSetProgressRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function TitleProgressBarSetProgressRunnable__new_2%(p_midletActivity%, p_progressCanvas%)
    Local this%
    TitleProgressBarSetProgressRunnable__clinit()
    this = jnew(jcid_TitleProgressBarSetProgressRunnable, jsize_TitleProgressBarSetProgressRunnable)
    TitleProgressBarSetProgressRunnable__init_2(this, p_midletActivity, p_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleProgressBarSetProgressRunnable__m_run_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_onSetProgress_2__hIS(TitleProgressBarSetProgressRunnable__uget_midletActivity(this), jr_d2i(jm_getValue_0(TitleProgressBarSetProgressRunnable__uget_progressCanvas(this))), jm_getText_0(TitleProgressBarSetProgressRunnable__uget_progressCanvas(this)))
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
        jm_put_4__hSOSU(TitleProgressBarSetProgressRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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

