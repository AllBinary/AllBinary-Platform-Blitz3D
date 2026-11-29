; jpackage org.allbinary.android.input.api3
; jclass HideVirtualKeyboardRunnable extends Object implements Runnable
; jfield HideVirtualKeyboardRunnable logUtil activity
Global HideVirtualKeyboardRunnable__sinit% = 0
Function HideVirtualKeyboardRunnable__clinit%()
    If (HideVirtualKeyboardRunnable__sinit <> 0) Then
        Return 0
    EndIf
    HideVirtualKeyboardRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HideVirtualKeyboardRunnable__initFields%(this%)
    HideVirtualKeyboardRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HideVirtualKeyboardRunnable__init_1%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HideVirtualKeyboardRunnable__initFields(this)
    HideVirtualKeyboardRunnable__uset_activity(this, l_activity)
    Return 0
    Return 0
End Function
Function HideVirtualKeyboardRunnable__new_1%(p_activity%)
    Local this%
    HideVirtualKeyboardRunnable__clinit()
    this = jnew(jcid_HideVirtualKeyboardRunnable, jsize_HideVirtualKeyboardRunnable)
    HideVirtualKeyboardRunnable__init_1(this, p_activity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HideVirtualKeyboardRunnable__m_run_0%(this%)
    Local l_commonStrings%, l_inputMethodManager%, l_viewCompositeInterface%, l_view%, l_token%
    Local jt_0%, l_e%
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_inputMethodManager = jm_getSystemService_1__hU(HideVirtualKeyboardRunnable__uget_activity(this), Context__sget_INPUT_METHOD_SERVICE())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_viewCompositeInterface = HideVirtualKeyboardRunnable__uget_activity(this)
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
        If (jm_getWindowToken_0(l_view) = 0) Then
            jm_putF_3__hSOS(HideVirtualKeyboardRunnable__uget_logUtil(this), jr_str(jls_54ec3b9e3e3b8b1d), this, jgetf_RUN(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_token = jm_getWindowToken_0(l_view)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_hideSoftInputFromWindow_2__hOI(l_inputMethodManager, l_token, 0)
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
        jm_put_4__hSOSU(HideVirtualKeyboardRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
; jstr jls_54ec3b9e3e3b8b1d "Unable to hide virtual keyboard as window token is null - This usually happens during loading when the view is not attached to a window"
; jstr jls_e8bf8aaae8bdd023 "Activity Null"

