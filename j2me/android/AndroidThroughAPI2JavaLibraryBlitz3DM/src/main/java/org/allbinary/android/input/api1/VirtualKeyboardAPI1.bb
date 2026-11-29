; jpackage org.allbinary.android.input.api1
; jclass VirtualKeyboardAPI1 extends VirtualKeyboard implements VirtualKeyboardEventListenerInterface
Global VirtualKeyboardAPI1__sinit% = 0
Global VirtualKeyboardAPI1__sv_MIN_API% = 0
Function VirtualKeyboardAPI1__sget_MIN_API%()
    VirtualKeyboardAPI1__clinit()
    Return VirtualKeyboardAPI1__sv_MIN_API
    Return 0
End Function
Function VirtualKeyboardAPI1__sset_MIN_API%(v%)
    VirtualKeyboardAPI1__clinit()
    VirtualKeyboardAPI1__sv_MIN_API = v
    Return v
    Return 0
End Function
Global VirtualKeyboardAPI1__sv_MAX_API% = 0
Function VirtualKeyboardAPI1__sget_MAX_API%()
    VirtualKeyboardAPI1__clinit()
    Return VirtualKeyboardAPI1__sv_MAX_API
    Return 0
End Function
Function VirtualKeyboardAPI1__sset_MAX_API%(v%)
    VirtualKeyboardAPI1__clinit()
    VirtualKeyboardAPI1__sv_MAX_API = v
    Return v
    Return 0
End Function
Function VirtualKeyboardAPI1__clinit%()
    If (VirtualKeyboardAPI1__sinit <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardAPI1__sinit = 1
    VirtualKeyboard__clinit()
    VirtualKeyboardAPI1__sv_MIN_API = 1
    VirtualKeyboardAPI1__sv_MAX_API = 2
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI1__initFields%(this%)
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI1__init_1%(this%, p_activity%)
    Local l_activity%
    l_activity = p_activity
    VirtualKeyboard__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardAPI1__initFields(this)
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI1__new_1%(p_activity%)
    Local this%
    VirtualKeyboardAPI1__clinit()
    this = jnew(jcid_VirtualKeyboardAPI1, jsize_VirtualKeyboardAPI1)
    VirtualKeyboardAPI1__init_1(this, p_activity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VirtualKeyboardAPI1__m_onVirtualKeyboardEvent_1__pO%(this%, p_virtualKeyboardEvent%)
    Local l_virtualKeyboardEvent%
    l_virtualKeyboardEvent = p_virtualKeyboardEvent
    VirtualKeyboard__m_onVirtualKeyboardEvent_1__hO(this, l_virtualKeyboardEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardAPI1__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    VirtualKeyboard__m_onEvent_1__hO(this, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

