; jpackage org.allbinary.game.ag.layer.hud.basic.notification
; jclass GameNotificationHud extends BasicHud implements GameNotificationListenerInterface
; jfield GameNotificationHud METHOD_NAME lastGameNotificationEvent
Global GameNotificationHud__sinit% = 0
Global GameNotificationHud__sv_NULL_GAME_NOTIFICATION% = 0
Function GameNotificationHud__sget_NULL_GAME_NOTIFICATION%()
    GameNotificationHud__clinit()
    Return GameNotificationHud__sv_NULL_GAME_NOTIFICATION
    Return 0
End Function
Function GameNotificationHud__sset_NULL_GAME_NOTIFICATION%(v%)
    GameNotificationHud__clinit()
    GameNotificationHud__sv_NULL_GAME_NOTIFICATION = v
    Return v
    Return 0
End Function
Function GameNotificationHud__clinit%()
    If (GameNotificationHud__sinit <> 0) Then
        Return 0
    EndIf
    GameNotificationHud__sinit = 1
    BasicHud__clinit()
    GameNotificationHud__sv_NULL_GAME_NOTIFICATION = GameNotificationHud__new_4(jgetf_TOPCENTER(BasicHudFactory__s_getInstance_0()), jgetf_HORIZONTAL(BasicHudFactory__s_getInstance_0()), 0, jgetf_RED(BasicColorFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function GameNotificationHud__initFields%(this%)
    GameNotificationHud__uset_METHOD_NAME(this, jr_str(jls_dfd6fad21ff954ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationHud__uset_lastGameNotificationEvent(this, GameNotification__sget_NULL_GAME_NOTIFICATION_EVENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameNotificationHud__init_4%(this%, p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local l_location%, l_direction%, l_bufferZone%, l_basicColor%
    l_location = p_location
    l_direction = p_direction
    l_bufferZone = p_bufferZone
    l_basicColor = p_basicColor
    BasicHud__init_4(this, l_location, l_direction, l_bufferZone, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationHud__initFields(this)
    Return 0
    Return 0
End Function
Function GameNotificationHud__new_4%(p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local this%
    GameNotificationHud__clinit()
    this = jnew(jcid_GameNotificationHud, jsize_GameNotificationHud)
    GameNotificationHud__init_4(this, p_location, p_direction, p_bufferZone, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameNotificationHud__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameNotificationHud__m_onGameNotificationEvent_1__pO%(this%, p_gameNotificationEvent%)
    Local l_gameNotificationEvent%
    l_gameNotificationEvent = p_gameNotificationEvent
    If (GameNotificationHud__uget_lastGameNotificationEvent(this) <> l_gameNotificationEvent) Then
        GameNotificationHud__uset_lastGameNotificationEvent(this, l_gameNotificationEvent)
        jm_putF_3__hSOS(GameNotificationHud__uget_logUtil(this), jm_getString_0(l_gameNotificationEvent), this, GameNotificationHud__uget_METHOD_NAME(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_add_4__hSUUU(this, jm_getString_0(l_gameNotificationEvent), jm_getSeconds_0(l_gameNotificationEvent), jm_getBasicColorP_0(l_gameNotificationEvent), jm_getPermanent_0(l_gameNotificationEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameNotificationHud__m_add_4__pSOOO%(this%, p_string%, p_seconds%, p_basicColor%, p_permanent%)
    Local l_string%, l_seconds%, l_basicColor%, l_permanent%
    l_string = p_string
    l_seconds = p_seconds
    l_basicColor = p_basicColor
    l_permanent = p_permanent
    Return 0
    Return 0
End Function
Function GameNotificationHud__m_processTick_0%(this%)
    Return 0
    Return 0
End Function
Function GameNotificationHud__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function GameNotificationHud__m_clear_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_dfd6fad21ff954ba "onGameNotificationEvent"

