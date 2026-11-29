; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass AndroidTitleProgressBar extends ProgressCanvas
; jfield AndroidTitleProgressBar showTitleProgressBarRunnable dismissTitleProgressBarRunnable progressDialogPortionSetProgressRunnable progressDialogSetProgressRunnable progressActivity portion
Global AndroidTitleProgressBar__sinit% = 0
Function AndroidTitleProgressBar__clinit%()
    If (AndroidTitleProgressBar__sinit <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__sinit = 1
    ProgressCanvas__clinit()
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__initFields%(this%)
    AndroidTitleProgressBar__uset_showTitleProgressBarRunnable(this, ShowTitleProgressBarRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__uset_dismissTitleProgressBarRunnable(this, DismissTitleProgressBarRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__uset_progressDialogPortionSetProgressRunnable(this, TitleProgressBarPortionSetProgressRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__uset_progressDialogSetProgressRunnable(this, TitleProgressBarSetProgressRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__uset_progressActivity(this, NullProgressActivity__sget_NULL_PROGRESS_ACTIVITY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__uset_portion(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__init_3%(this%, p_title%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_title = p_title
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ProgressCanvas__init_3(this, l_title, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__initFields(this)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__new_3%(p_title%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    AndroidTitleProgressBar__clinit()
    this = jnew(jcid_AndroidTitleProgressBar, jsize_AndroidTitleProgressBar)
    AndroidTitleProgressBar__init_3(this, p_title, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidTitleProgressBar__m_init_1__pO%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    AndroidTitleProgressBar__uset_progressActivity(this, l_activity)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__m_isInitialized_0%(this%)
    If (AndroidTitleProgressBar__uget_progressActivity(this) <> NullProgressActivity__sget_NULL_PROGRESS_ACTIVITY()) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__m_start_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(AndroidTitleProgressBar__uget_logUtil(this), jgetf_START(AndroidTitleProgressBar__uget_commonStrings(this)), this, jgetf_START_METHOD_NAME(AndroidTitleProgressBar__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        ProgressCanvas__m_start_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidTitleProgressBar__uget_progressActivity(this), AndroidTitleProgressBar__uget_showTitleProgressBarRunnable(this))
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
        jm_put_4__hSOSU(AndroidTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidTitleProgressBar__uget_commonStrings(this)), this, jgetf_START_METHOD_NAME(AndroidTitleProgressBar__uget_commonStrings(this)), l_e)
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
Function AndroidTitleProgressBar__m_end_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(AndroidTitleProgressBar__uget_logUtil(this), jgetf_START(AndroidTitleProgressBar__uget_commonStrings(this)), this, jgetf_END_METHOD_NAME(AndroidTitleProgressBar__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidTitleProgressBar__uget_progressActivity(this), AndroidTitleProgressBar__uget_dismissTitleProgressBarRunnable(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ProgressCanvas__m_end_0(this)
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
        jm_put_4__hSOSU(AndroidTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidTitleProgressBar__uget_commonStrings(this)), this, jgetf_END_METHOD_NAME(AndroidTitleProgressBar__uget_commonStrings(this)), l_e)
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
Function AndroidTitleProgressBar__m_addPortion_3__pISI%(this%, p_value%, p_text%, p_index%)
    Local l_value%, l_text%, l_index%, jt_0%, l_e%
    l_value = p_value
    l_text = p_text
    l_index = p_index
    Repeat
        ProgressCanvas__m_addPortion_3__hISI(this, l_value, l_text, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        AndroidTitleProgressBar__uset_portion(this, l_value)
        jm_runOnUiThread_1__hO(AndroidTitleProgressBar__uget_progressActivity(this), AndroidTitleProgressBar__uget_progressDialogPortionSetProgressRunnable(this))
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
        jm_put_4__hSOUU(AndroidTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidTitleProgressBar__uget_commonStrings(this)), this, AndroidTitleProgressBar__uget_ADD_PORTION(this), l_e)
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
Function AndroidTitleProgressBar__m_addNormalPortion_2__pIS%(this%, p_value%, p_text%)
    Local l_value%, l_text%, jt_0%, l_e%
    l_value = p_value
    l_text = p_text
    Repeat
        ProgressCanvas__m_addNormalPortion_2__hIS(this, l_value, l_text)
        If (jexc <> 0) Then
            Exit
        EndIf
        AndroidTitleProgressBar__uset_portion(this, l_value)
        jm_runOnUiThread_1__hO(AndroidTitleProgressBar__uget_progressActivity(this), AndroidTitleProgressBar__uget_progressDialogPortionSetProgressRunnable(this))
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
        jm_put_4__hSOUU(AndroidTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidTitleProgressBar__uget_commonStrings(this)), this, AndroidTitleProgressBar__uget_ADD_PORTION(this), l_e)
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
Function AndroidTitleProgressBar__m_setValue_1__pI%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        ProgressCanvas__m_setValue_1__hI(this, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_runOnUiThread_1__hO(AndroidTitleProgressBar__uget_progressActivity(this), AndroidTitleProgressBar__uget_progressDialogSetProgressRunnable(this))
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
        jm_put_4__hSOSU(AndroidTitleProgressBar__uget_logUtil(this), jgetf_EXCEPTION(AndroidTitleProgressBar__uget_commonStrings(this)), this, jr_str(jls_d8d86578aa4d5aff), l_e)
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
Function AndroidTitleProgressBar__m_waitUntilDisplayed_0%(this%)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
; jclass TitleProgressBarSetProgressRunnable extends ProgressCanvas implements Runnable
; jfield TitleProgressBarSetProgressRunnable jouter androidTitleProgressBar
; jouter TitleProgressBarSetProgressRunnable AndroidTitleProgressBar
Global TitleProgressBarSetProgressRunnable__sinit% = 0
Function TitleProgressBarSetProgressRunnable__clinit%()
    If (TitleProgressBarSetProgressRunnable__sinit <> 0) Then
        Return 0
    EndIf
    TitleProgressBarSetProgressRunnable__sinit = 1
    ProgressCanvas__clinit()
    Return 0
    Return 0
End Function
Function TitleProgressBarSetProgressRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__init_1%(this%, p_androidTitleProgressBar%)
    Local l_androidTitleProgressBar%
    l_androidTitleProgressBar = p_androidTitleProgressBar
    ProgressCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__initFields(this)
    AndroidTitleProgressBar__uset_androidTitleProgressBar(this, l_androidTitleProgressBar)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__new_1%(p_androidTitleProgressBar%)
    Local this%
    AndroidTitleProgressBar__clinit()
    this = jnew(jcid_AndroidTitleProgressBar, jsize_AndroidTitleProgressBar)
    AndroidTitleProgressBar__init_1(this, p_androidTitleProgressBar)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidTitleProgressBar__m_run_0%(this%)
    Local l_logUtil%, l_commonStrings%, l_value%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_value = jr_d2i(jm_getValue_0(AndroidTitleProgressBar__uget_androidTitleProgressBar(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onTitleProgressBarSetProgress_1__hI(jgetf_progressActivity(AndroidTitleProgressBar__uget_androidTitleProgressBar(this)), l_value)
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
; jclass TitleProgressBarPortionSetProgressRunnable extends ProgressCanvas implements Runnable
; jfield TitleProgressBarPortionSetProgressRunnable jouter androidTitleProgressBar
; jouter TitleProgressBarPortionSetProgressRunnable AndroidTitleProgressBar
Global TitleProgressBarPortionSetProgressRunnable__sinit% = 0
Function TitleProgressBarPortionSetProgressRunnable__clinit%()
    If (TitleProgressBarPortionSetProgressRunnable__sinit <> 0) Then
        Return 0
    EndIf
    TitleProgressBarPortionSetProgressRunnable__sinit = 1
    ProgressCanvas__clinit()
    Return 0
    Return 0
End Function
Function TitleProgressBarPortionSetProgressRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__init_1%(this%, p_androidTitleProgressBar%)
    Local l_androidTitleProgressBar%
    l_androidTitleProgressBar = p_androidTitleProgressBar
    ProgressCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__initFields(this)
    AndroidTitleProgressBar__uset_androidTitleProgressBar(this, l_androidTitleProgressBar)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__new_1%(p_androidTitleProgressBar%)
    Local this%
    AndroidTitleProgressBar__clinit()
    this = jnew(jcid_AndroidTitleProgressBar, jsize_AndroidTitleProgressBar)
    AndroidTitleProgressBar__init_1(this, p_androidTitleProgressBar)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidTitleProgressBar__m_run_0%(this%)
    Local l_logUtil%, l_commonStrings%, l_value%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_value = (jd((jf(jm_getValue_0(AndroidTitleProgressBar__uget_androidTitleProgressBar(this))) + jf(jd((jf(jm_getMaxValue_0(AndroidTitleProgressBar__uget_androidTitleProgressBar(this))) / jf(jgetf_portion(AndroidTitleProgressBar__uget_androidTitleProgressBar(this)))))))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onTitleProgressBarSetProgress_1__hI(jgetf_progressActivity(AndroidTitleProgressBar__uget_androidTitleProgressBar(this)), l_value)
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
; jclass ShowTitleProgressBarRunnable extends ProgressCanvas implements Runnable
; jfield ShowTitleProgressBarRunnable jouter androidTitleProgressBar
; jouter ShowTitleProgressBarRunnable AndroidTitleProgressBar
Global ShowTitleProgressBarRunnable__sinit% = 0
Function ShowTitleProgressBarRunnable__clinit%()
    If (ShowTitleProgressBarRunnable__sinit <> 0) Then
        Return 0
    EndIf
    ShowTitleProgressBarRunnable__sinit = 1
    ProgressCanvas__clinit()
    Return 0
    Return 0
End Function
Function ShowTitleProgressBarRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__init_1%(this%, p_androidTitleProgressBar%)
    Local l_androidTitleProgressBar%
    l_androidTitleProgressBar = p_androidTitleProgressBar
    ProgressCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__initFields(this)
    AndroidTitleProgressBar__uset_androidTitleProgressBar(this, l_androidTitleProgressBar)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__new_1%(p_androidTitleProgressBar%)
    Local this%
    AndroidTitleProgressBar__clinit()
    this = jnew(jcid_AndroidTitleProgressBar, jsize_AndroidTitleProgressBar)
    AndroidTitleProgressBar__init_1(this, p_androidTitleProgressBar)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidTitleProgressBar__m_run_0%(this%)
    Local l_logUtil%, l_commonStrings%, l_maxValue%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_maxValue = jr_d2i(jm_getMaxValue_0(AndroidTitleProgressBar__uget_androidTitleProgressBar(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onShowTitleProgressBar_2__hIZ(jgetf_progressActivity(AndroidTitleProgressBar__uget_androidTitleProgressBar(this)), l_maxValue, 0)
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
; jclass DismissTitleProgressBarRunnable extends ProgressCanvas implements Runnable
; jfield DismissTitleProgressBarRunnable jouter androidTitleProgressBar
; jouter DismissTitleProgressBarRunnable AndroidTitleProgressBar
Global DismissTitleProgressBarRunnable__sinit% = 0
Function DismissTitleProgressBarRunnable__clinit%()
    If (DismissTitleProgressBarRunnable__sinit <> 0) Then
        Return 0
    EndIf
    DismissTitleProgressBarRunnable__sinit = 1
    ProgressCanvas__clinit()
    Return 0
    Return 0
End Function
Function DismissTitleProgressBarRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__init_1%(this%, p_androidTitleProgressBar%)
    Local l_androidTitleProgressBar%
    l_androidTitleProgressBar = p_androidTitleProgressBar
    ProgressCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidTitleProgressBar__initFields(this)
    AndroidTitleProgressBar__uset_androidTitleProgressBar(this, l_androidTitleProgressBar)
    Return 0
    Return 0
End Function
Function AndroidTitleProgressBar__new_1%(p_androidTitleProgressBar%)
    Local this%
    AndroidTitleProgressBar__clinit()
    this = jnew(jcid_AndroidTitleProgressBar, jsize_AndroidTitleProgressBar)
    AndroidTitleProgressBar__init_1(this, p_androidTitleProgressBar)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidTitleProgressBar__m_run_0%(this%)
    Local l_logUtil%, l_commonStrings%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_onDismissTitleProgressBar_0(jgetf_progressActivity(AndroidTitleProgressBar__uget_androidTitleProgressBar(this)))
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
; jstr jls_d8d86578aa4d5aff "setValue"

