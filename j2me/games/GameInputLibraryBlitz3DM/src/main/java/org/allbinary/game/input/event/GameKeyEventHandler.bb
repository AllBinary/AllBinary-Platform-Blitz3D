; jpackage org.allbinary.game.input.event
; jclass GameKeyEventHandler extends Object
; jfield GameKeyEventHandler logUtil commonStrings pressGameKeyEventHandler upGameKeyEventHandler downGameKeyEventHandler
Global GameKeyEventHandler__sinit% = 0
Global GameKeyEventHandler__sv_instance% = 0
Function GameKeyEventHandler__sget_instance%()
    GameKeyEventHandler__clinit()
    Return GameKeyEventHandler__sv_instance
    Return 0
End Function
Function GameKeyEventHandler__sset_instance%(v%)
    GameKeyEventHandler__clinit()
    GameKeyEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function GameKeyEventHandler__clinit%()
    If (GameKeyEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyEventHandler__sinit = 1
    Object__clinit()
    GameKeyEventHandler__sv_instance = GameKeyEventHandler__new_0()
    Return 0
    Return 0
End Function
Function GameKeyEventHandler__initFields%(this%)
    GameKeyEventHandler__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventHandler__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventHandler__uset_pressGameKeyEventHandler(this, PressGameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventHandler__uset_upGameKeyEventHandler(this, UpGameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventHandler__uset_downGameKeyEventHandler(this, DownGameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyEventHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameKeyEventHandler__initFields(this)
    Return 0
End Function
Function GameKeyEventHandler__new_0%()
    Local this%
    GameKeyEventHandler__clinit()
    this = jnew(jcid_GameKeyEventHandler, jsize_GameKeyEventHandler)
    GameKeyEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyEventHandler__s_getInstance_0%()
    GameKeyEventHandler__clinit()
    Return GameKeyEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function GameKeyEventHandler__m_removeAllListeners_0%(this%)
    jm_removeAllListeners_0(GameKeyEventHandler__uget_pressGameKeyEventHandler(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(GameKeyEventHandler__uget_upGameKeyEventHandler(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(GameKeyEventHandler__uget_downGameKeyEventHandler(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyEventHandler__m_addListenerForPlayer_2__pOI%(this%, p_eventListenerInterface%, p_playerInputId%)
    Local l_eventListenerInterface%, l_playerInputId%
    l_eventListenerInterface = p_eventListenerInterface
    l_playerInputId = p_playerInputId
    jm_putF_3__hSOS(GameKeyEventHandler__uget_logUtil(this), jm_toString_0(l_eventListenerInterface), this, jgetf_ADD_LISTENER(GameKeyEventHandler__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerSingleThreaded_1__hO__xEventListenerInterface(GameKeyEventHandler__uget_pressGameKeyEventHandler(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerSingleThreaded_1__hO__xEventListenerInterface(jm_getInstanceForPlayer_1__hI(GameKeyEventHandler__uget_upGameKeyEventHandler(this), l_playerInputId), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerSingleThreaded_1__hO__xEventListenerInterface(jm_getInstanceForPlayer_1__hI(GameKeyEventHandler__uget_downGameKeyEventHandler(this), l_playerInputId), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyEventHandler__m_addListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_putF_3__hSOS(GameKeyEventHandler__uget_logUtil(this), jm_toString_0(l_eventListenerInterface), this, jgetf_ADD_LISTENER(GameKeyEventHandler__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerSingleThreaded_1__hO__xEventListenerInterface(GameKeyEventHandler__uget_pressGameKeyEventHandler(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerSingleThreaded_1__hO__xEventListenerInterface(GameKeyEventHandler__uget_upGameKeyEventHandler(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerSingleThreaded_1__hO__xEventListenerInterface(GameKeyEventHandler__uget_downGameKeyEventHandler(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_putF_3__hSOS(GameKeyEventHandler__uget_logUtil(this), jm_toString_0(l_eventListenerInterface), this, jgetf_REMOVE_LISTENER(GameKeyEventHandler__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface(GameKeyEventHandler__uget_pressGameKeyEventHandler(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface(GameKeyEventHandler__uget_upGameKeyEventHandler(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface(GameKeyEventHandler__uget_downGameKeyEventHandler(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

