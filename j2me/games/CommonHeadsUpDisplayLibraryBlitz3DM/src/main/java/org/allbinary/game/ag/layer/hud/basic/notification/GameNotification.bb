; jpackage org.allbinary.game.ag.layer.hud.basic.notification
; jclass GameNotification extends Object
; jfield GameNotification stringList timeList colorList
Global GameNotification__sinit% = 0
Global GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT% = 0
Function GameNotification__sget_NULL_GAME_NOTIFICATION_EVENT%()
    GameNotification__clinit()
    Return GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT
    Return 0
End Function
Function GameNotification__sset_NULL_GAME_NOTIFICATION_EVENT%(v%)
    GameNotification__clinit()
    GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT = v
    Return v
    Return 0
End Function
Function GameNotification__clinit%()
    If (GameNotification__sinit <> 0) Then
        Return 0
    EndIf
    GameNotification__sinit = 1
    Object__clinit()
    GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT = GameNotificationEvent__new_5(jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Integer__new_1(0), jgetf_RED(BasicColorFactory__s_getInstance_0()), jgetf_FALSE(BooleanFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function GameNotification__initFields%(this%)
    GameNotification__uset_stringList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotification__uset_timeList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotification__uset_colorList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameNotification__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameNotification__initFields(this)
    Return 0
End Function
Function GameNotification__new_0%()
    Local this%
    GameNotification__clinit()
    this = jnew(jcid_GameNotification, jsize_GameNotification)
    GameNotification__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameNotification__m_add_3__pSOO%(this%, p_string%, p_seconds%, p_basicColor%)
    Local l_string%, l_seconds%, l_basicColor%
    l_string = p_string
    l_seconds = p_seconds
    l_basicColor = p_basicColor
    If (jm_contains_1__hS(GameNotification__uget_stringList(this), l_string) = 0) Then
        jm_add_1__hS(GameNotification__uget_stringList(this), l_string)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xInteger(GameNotification__uget_timeList(this), l_seconds)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xBasicColor(GameNotification__uget_colorList(this), l_basicColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameNotification__m_clear_0%(this%)
    jm_clear_0(GameNotification__uget_stringList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GameNotification__uget_timeList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GameNotification__uget_colorList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameNotification__m_getSize_0%(this%)
    Return jm_size_0(GameNotification__uget_stringList(this))
    Return 0
    Return 0
End Function

