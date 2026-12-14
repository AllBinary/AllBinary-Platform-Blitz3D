; jpackage org.allbinary.game.input
; jclass PlayerGameInput extends GameInput implements GameKeyEventListenerInterface
; jfield PlayerGameInput gameInputStrings playerInputId
Global PlayerGameInput__sinit% = 0
Function PlayerGameInput__clinit%()
    If (PlayerGameInput__sinit <> 0) Then
        Return 0
    EndIf
    PlayerGameInput__sinit = 1
    GameInput__clinit()
    Return 0
    Return 0
End Function
Function PlayerGameInput__initFields%(this%)
    PlayerGameInput__uset_gameInputStrings(this, GameInputStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInput__init_3%(this%, p_gameKeyEventList%, p_removalGameKeyEventList%, p_playerInputId%)
    Local l_gameKeyEventList%, l_removalGameKeyEventList%, l_playerInputId%
    l_gameKeyEventList = p_gameKeyEventList
    l_removalGameKeyEventList = p_removalGameKeyEventList
    l_playerInputId = p_playerInputId
    GameInput__init_2(this, l_gameKeyEventList, l_removalGameKeyEventList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameInput__initFields(this)
    PlayerGameInput__uset_playerInputId(this, l_playerInputId)
    Return 0
    Return 0
End Function
Function PlayerGameInput__new_3%(p_gameKeyEventList%, p_removalGameKeyEventList%, p_playerInputId%)
    Local this%
    PlayerGameInput__clinit()
    this = jnew(jcid_PlayerGameInput, jsize_PlayerGameInput)
    PlayerGameInput__init_3(this, p_gameKeyEventList, p_removalGameKeyEventList, p_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerGameInput__m_onPressGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    jm_add_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addForRemoval_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInput__m_onDownGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    jm_add_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInput__m_onDownKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    jm_add_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addForRemoval_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInput__m_onDownKey_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_toString_0(l_gameKeyEvent))), this, jgetf_ON_DOWN_GAME_KEY(PlayerGameInput__uget_gameInputStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInput__m_onUpGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    jm_addForRemoval_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInput__m_onUpKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function PlayerGameInput__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInput__m_getPlayerInputId_0%(this%)
    Return PlayerGameInput__uget_playerInputId(this)
    Return 0
    Return 0
End Function

