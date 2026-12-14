; jpackage org.allbinary.game.layer.hud.event
; jclass GameNotificationEvent extends AllBinaryEventObject
; jfield GameNotificationEvent string seconds basicColor removeable
Global GameNotificationEvent__sinit% = 0
Function GameNotificationEvent__clinit%()
    If (GameNotificationEvent__sinit <> 0) Then
        Return 0
    EndIf
    GameNotificationEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function GameNotificationEvent__initFields%(this%)
    GameNotificationEvent__uset_string(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationEvent__uset_basicColor(this, jgetf_BLACK(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameNotificationEvent__init_5%(this%, p_anyType%, p_string%, p_seconds%, p_basicColor%, p_permanent%)
    Local l_anyType%, l_string%, l_seconds%, l_basicColor%, l_permanent%
    l_anyType = p_anyType
    l_string = p_string
    l_seconds = p_seconds
    l_basicColor = p_basicColor
    l_permanent = p_permanent
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationEvent__initFields(this)
    jm_setString_1__hS(this, l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationEvent__uset_seconds(this, l_seconds)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameNotificationEvent__uset_removeable(this, l_permanent)
    Return 0
    Return 0
End Function
Function GameNotificationEvent__new_5%(p_anyType%, p_string%, p_seconds%, p_basicColor%, p_permanent%)
    Local this%
    GameNotificationEvent__clinit()
    this = jnew(jcid_GameNotificationEvent, jsize_GameNotificationEvent)
    GameNotificationEvent__init_5(this, p_anyType, p_string, p_seconds, p_basicColor, p_permanent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameNotificationEvent__m_getString_0%(this%)
    Return GameNotificationEvent__uget_string(this)
    Return 0
    Return 0
End Function
Function GameNotificationEvent__m_getSeconds_0%(this%)
    Return GameNotificationEvent__uget_seconds(this)
    Return 0
    Return 0
End Function
Function GameNotificationEvent__m_getBasicColorP_0%(this%)
    Return GameNotificationEvent__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function GameNotificationEvent__m_getPermanent_0%(this%)
    Return GameNotificationEvent__uget_removeable(this)
    Return 0
    Return 0
End Function
Function GameNotificationEvent__m_setString_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    GameNotificationEvent__uset_string(this, l_string)
    Return 0
    Return 0
End Function
Function GameNotificationEvent__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    GameNotificationEvent__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function

