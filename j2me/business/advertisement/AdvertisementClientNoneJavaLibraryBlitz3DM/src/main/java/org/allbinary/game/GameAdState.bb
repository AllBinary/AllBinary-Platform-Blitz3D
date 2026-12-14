; jpackage org.allbinary.game
; jclass GameAdState extends GameAdStateBase implements VirtualKeyboardEventListenerInterface
Global GameAdState__sinit% = 0
Function GameAdState__clinit%()
    If (GameAdState__sinit <> 0) Then
        Return 0
    EndIf
    GameAdState__sinit = 1
    GameAdStateBase__clinit()
    Return 0
    Return 0
End Function
Function GameAdState__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameAdState__init_1%(this%, p_adConfiguration%)
    Local l_adConfiguration%
    l_adConfiguration = p_adConfiguration
    GameAdStateBase__init_1(this, l_adConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameAdState__initFields(this)
    jm_addListenerInterface_1__hO(VirtualKeyboardEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameAdState__new_1%(p_adConfiguration%)
    Local this%
    GameAdState__clinit()
    this = jnew(jcid_GameAdState, jsize_GameAdState)
    GameAdState__init_1(this, p_adConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameAdState__m_onVirtualKeyboardEvent_1__pO%(this%, p_virtualKeyboardEvent%)
    Local l_virtualKeyboardEvent%
    l_virtualKeyboardEvent = p_virtualKeyboardEvent
    Return 0
    Return 0
End Function
Function GameAdState__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    GameAdStateBase__m_onEvent_1__hO__xAllBinaryEventObject(this, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

