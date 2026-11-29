; jpackage org.allbinary.android.input.api3
; jclass VirtualKeyboardAPI3 extends VirtualKeyboard implements VirtualKeyboardEventListenerInterface
; jfield VirtualKeyboardAPI3 virtualKeyboard activity showVirtualKeyboardRunnable hideVirtualKeyboardRunnable
Global VirtualKeyboardAPI3__sinit% = 0
Global VirtualKeyboardAPI3__sv_MAX_API% = 0
Function VirtualKeyboardAPI3__sget_MAX_API%()
    VirtualKeyboardAPI3__clinit()
    Return VirtualKeyboardAPI3__sv_MAX_API
    Return 0
End Function
Function VirtualKeyboardAPI3__sset_MAX_API%(v%)
    VirtualKeyboardAPI3__clinit()
    VirtualKeyboardAPI3__sv_MAX_API = v
    Return v
    Return 0
End Function
Global VirtualKeyboardAPI3__sv_MIN_API% = 0
Function VirtualKeyboardAPI3__sget_MIN_API%()
    VirtualKeyboardAPI3__clinit()
    Return VirtualKeyboardAPI3__sv_MIN_API
    Return 0
End Function
Function VirtualKeyboardAPI3__sset_MIN_API%(v%)
    VirtualKeyboardAPI3__clinit()
    VirtualKeyboardAPI3__sv_MIN_API = v
    Return v
    Return 0
End Function
Function VirtualKeyboardAPI3__clinit%()
    If (VirtualKeyboardAPI3__sinit <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardAPI3__sinit = 1
    VirtualKeyboard__clinit()
    VirtualKeyboardAPI3__sv_MAX_API = Integer__sget_MAX_VALUE()
    VirtualKeyboardAPI3__sv_MIN_API = 3
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__initFields%(this%)
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__init_1%(this%, p_activity%)
    Local l_activity%, l_virtualKeyboardEventHandler%
    l_activity = p_activity
    VirtualKeyboard__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardAPI3__initFields(this)
    VirtualKeyboardAPI3__uset_activity(this, l_activity)
    VirtualKeyboardAPI3__uset_showVirtualKeyboardRunnable(this, ShowVirtualKeyboardRunnable__new_1(VirtualKeyboardAPI3__uget_activity(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardAPI3__uset_hideVirtualKeyboardRunnable(this, HideVirtualKeyboardRunnable__new_1(VirtualKeyboardAPI3__uget_activity(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_virtualKeyboardEventHandler = VirtualKeyboardEventHandler__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(l_virtualKeyboardEventHandler)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(l_virtualKeyboardEventHandler, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__new_1%(p_activity%)
    Local this%
    VirtualKeyboardAPI3__clinit()
    this = jnew(jcid_VirtualKeyboardAPI3, jsize_VirtualKeyboardAPI3)
    VirtualKeyboardAPI3__init_1(this, p_activity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VirtualKeyboardAPI3__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__m_onVirtualKeyboardEvent_1__pO%(this%, p_virtualKeyboardEvent%)
    Local l_virtualKeyboardEvent%, l_isShow%
    l_virtualKeyboardEvent = p_virtualKeyboardEvent
    l_isShow = jm_getSource_0(l_virtualKeyboardEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_booleanValue_0(l_isShow) <> 0) Then
        jm_showVirtualKeyboard_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_hideVirtualKeyboard_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__m_forceHide_0%(this%)
    jm_hideVirtualKeyboard_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__m_hide_0%(this%)
    If (VirtualKeyboardAPI3__uget_virtualKeyboard(this) <> 0) Then
        jm_forceHide_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__m_showVirtualKeyboard_0%(this%)
    jm_runOnUiThread_1__hO(VirtualKeyboardAPI3__uget_activity(this), VirtualKeyboardAPI3__uget_showVirtualKeyboardRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardAPI3__uset_virtualKeyboard(this, 1)
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI3__m_hideVirtualKeyboard_0%(this%)
    jm_runOnUiThread_1__hO(VirtualKeyboardAPI3__uget_activity(this), VirtualKeyboardAPI3__uget_hideVirtualKeyboardRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardAPI3__uset_virtualKeyboard(this, 0)
    Return 0
    Return 0
End Function

