; jpackage org.allbinary.game.layer.hud.event
; jclass GameNotificationEventHandler extends BasicEventHandler
; jfield GameNotificationEventHandler enabled
Global GameNotificationEventHandler__sinit% = 0
Global GameNotificationEventHandler__sv_instance% = 0
Function GameNotificationEventHandler__sget_instance%()
    GameNotificationEventHandler__clinit()
    Return GameNotificationEventHandler__sv_instance
    Return 0
End Function
Function GameNotificationEventHandler__sset_instance%(v%)
    GameNotificationEventHandler__clinit()
    GameNotificationEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function GameNotificationEventHandler__clinit%()
    If (GameNotificationEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    GameNotificationEventHandler__sinit = 1
    BasicEventHandler__clinit()
    GameNotificationEventHandler__sv_instance = GameNotificationEventHandler__new_0()
    Return 0
    Return 0
End Function
Function GameNotificationEventHandler__initFields%(this%)
    GameNotificationEventHandler__uset_enabled(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameNotificationEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function GameNotificationEventHandler__new_0%()
    Local this%
    GameNotificationEventHandler__clinit()
    this = jnew(jcid_GameNotificationEventHandler, jsize_GameNotificationEventHandler)
    GameNotificationEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameNotificationEventHandler__m_removeAllListeners_0%(this%)
    Local l_eventListenerInterface%, l_list%
    l_eventListenerInterface = NullEventListener__sget_NULL_EVENT_LISTENER()
    l_list = GameNotificationEventHandler__uget_eventListenerInterfaceList(this)
    If (jm_size_0(l_list) > 0) Then
        l_eventListenerInterface = jr_aget(jgetf_objectArray(l_list), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BasicEventHandler__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_eventListenerInterface <> NullEventListener__sget_NULL_EVENT_LISTENER()) Then
        jm_addListenerInterface_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameNotificationEventHandler__s_getInstance_0%()
    GameNotificationEventHandler__clinit()
    Return GameNotificationEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function GameNotificationEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_gameNotificationListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    If (GameNotificationEventHandler__uget_enabled(this) = 0) Then
        Return 0
    EndIf
    l_gameNotificationListenerInterface = l_eventListenerInterface
    jm_onGameNotificationEvent_1__hO__xGameNotificationEvent(l_gameNotificationListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

