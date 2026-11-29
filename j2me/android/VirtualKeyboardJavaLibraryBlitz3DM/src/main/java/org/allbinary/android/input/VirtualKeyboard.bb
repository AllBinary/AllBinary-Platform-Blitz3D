; jpackage org.allbinary.android.input
; jclass VirtualKeyboard extends Object
Global VirtualKeyboard__sinit% = 0
Global VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD% = 0
Function VirtualKeyboard__sget_NULL_VIRTUAL_KEYBOARD%()
    VirtualKeyboard__clinit()
    Return VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD
    Return 0
End Function
Function VirtualKeyboard__sset_NULL_VIRTUAL_KEYBOARD%(v%)
    VirtualKeyboard__clinit()
    VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD = v
    Return v
    Return 0
End Function
Function VirtualKeyboard__clinit%()
    If (VirtualKeyboard__sinit <> 0) Then
        Return 0
    EndIf
    VirtualKeyboard__sinit = 1
    Object__clinit()
    VirtualKeyboard__sv_NULL_VIRTUAL_KEYBOARD = VirtualKeyboard__new_0()
    Return 0
    Return 0
End Function
Function VirtualKeyboard__initFields%(this%)
    Return 0
    Return 0
End Function
Function VirtualKeyboard__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VirtualKeyboard__initFields(this)
    Return 0
End Function
Function VirtualKeyboard__new_0%()
    Local this%
    VirtualKeyboard__clinit()
    this = jnew(jcid_VirtualKeyboard, jsize_VirtualKeyboard)
    VirtualKeyboard__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VirtualKeyboard__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboard__m_onVirtualKeyboardEvent_1__pO%(this%, p_virtualKeyboardEvent%)
    Local l_virtualKeyboardEvent%
    l_virtualKeyboardEvent = p_virtualKeyboardEvent
    Return 0
    Return 0
End Function
Function VirtualKeyboard__m_forceHide_0%(this%)
    Return 0
    Return 0
End Function
Function VirtualKeyboard__m_hide_0%(this%)
    Return 0
    Return 0
End Function

