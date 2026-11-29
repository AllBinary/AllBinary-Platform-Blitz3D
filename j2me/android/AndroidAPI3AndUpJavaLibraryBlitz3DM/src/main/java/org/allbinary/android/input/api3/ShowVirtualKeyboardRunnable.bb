; jpackage org.allbinary.android.input.api3
; jclass ShowVirtualKeyboardRunnable extends Object implements Runnable
; jfield ShowVirtualKeyboardRunnable logUtil activity
Global ShowVirtualKeyboardRunnable__sinit% = 0
Function ShowVirtualKeyboardRunnable__clinit%()
    If (ShowVirtualKeyboardRunnable__sinit <> 0) Then
        Return 0
    EndIf
    ShowVirtualKeyboardRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ShowVirtualKeyboardRunnable__initFields%(this%)
    ShowVirtualKeyboardRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShowVirtualKeyboardRunnable__init_1%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShowVirtualKeyboardRunnable__initFields(this)
    ShowVirtualKeyboardRunnable__uset_activity(this, l_activity)
    Return 0
    Return 0
End Function
Function ShowVirtualKeyboardRunnable__new_1%(p_activity%)
    Local this%
    ShowVirtualKeyboardRunnable__clinit()
    this = jnew(jcid_ShowVirtualKeyboardRunnable, jsize_ShowVirtualKeyboardRunnable)
    ShowVirtualKeyboardRunnable__init_1(this, p_activity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShowVirtualKeyboardRunnable__m_run_0%(this%)
    Local l_inputMethodManager%, l_viewCompositeInterface%, l_view%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_inputMethodManager = jm_getSystemService_1__hU(ShowVirtualKeyboardRunnable__uget_activity(this), Context__sget_INPUT_METHOD_SERVICE())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_viewCompositeInterface = ShowVirtualKeyboardRunnable__uget_activity(this)
        If (l_viewCompositeInterface = 0) Then
            ForcedLogUtil__s_log_2__hSO(jr_str(jls_e8bf8aaae8bdd023), this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_view = jm_getView_0(l_viewCompositeInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_toggleSoftInputFromWindow_3__hUUI(l_inputMethodManager, jm_getWindowToken_0(l_view), InputMethodManager__sget_SHOW_FORCED(), 0)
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
        jm_put_4__hSOSU(ShowVirtualKeyboardRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
; jstr jls_e8bf8aaae8bdd023 "Activity Null"

