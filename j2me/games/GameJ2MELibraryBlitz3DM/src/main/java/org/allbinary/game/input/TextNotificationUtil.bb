; jpackage org.allbinary.game.input
; jclass TextNotificationUtil extends Object
; jfield TextNotificationUtil TWO FALSE gameNotificationEventHandler
Global TextNotificationUtil__sinit% = 0
Global TextNotificationUtil__sv_instance% = 0
Function TextNotificationUtil__sget_instance%()
    TextNotificationUtil__clinit()
    Return TextNotificationUtil__sv_instance
    Return 0
End Function
Function TextNotificationUtil__sset_instance%(v%)
    TextNotificationUtil__clinit()
    TextNotificationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TextNotificationUtil__clinit%()
    If (TextNotificationUtil__sinit <> 0) Then
        Return 0
    EndIf
    TextNotificationUtil__sinit = 1
    Object__clinit()
    TextNotificationUtil__sv_instance = TextNotificationUtil__new_0()
    Return 0
    Return 0
End Function
Function TextNotificationUtil__initFields%(this%)
    TextNotificationUtil__uset_TWO(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextNotificationUtil__uset_FALSE(this, jgetf_FALSE(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextNotificationUtil__uset_gameNotificationEventHandler(this, GameNotificationEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextNotificationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TextNotificationUtil__initFields(this)
    Return 0
End Function
Function TextNotificationUtil__new_0%()
    Local this%
    TextNotificationUtil__clinit()
    this = jnew(jcid_TextNotificationUtil, jsize_TextNotificationUtil)
    TextNotificationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextNotificationUtil__s_getInstance_0%()
    TextNotificationUtil__clinit()
    Return TextNotificationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TextNotificationUtil__m_fireError_1__pS%(this%, p_message%)
    Local l_message%
    l_message = p_message
    jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), ErrorSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fire_1__hS(this, l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextNotificationUtil__m_fireNew_1__pS%(this%, p_message%)
    Local l_message%
    l_message = p_message
    jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fire_1__hS(this, l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextNotificationUtil__m_fireSuccess_1__pS%(this%, p_message%)
    Local l_message%
    l_message = p_message
    jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fire_1__hS(this, l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextNotificationUtil__m_fire_1__pS%(this%, p_message%)
    Local l_message%, l_gameNotificationEvent%
    l_message = p_message
    l_gameNotificationEvent = GameNotificationEvent__new_5(this, l_message, TextNotificationUtil__uget_TWO(this), jgetf_RED(BasicColorFactory__s_getInstance_0()), TextNotificationUtil__uget_FALSE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xGameNotificationEvent(TextNotificationUtil__uget_gameNotificationEventHandler(this), l_gameNotificationEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

