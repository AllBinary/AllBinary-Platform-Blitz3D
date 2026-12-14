; jpackage org.allbinary.game.input.event
; jclass UpGameKeyEventHandler extends UpGameKeyEventHandlerBase
; jfield UpGameKeyEventHandler playerInputIdFactory
Global UpGameKeyEventHandler__sinit% = 0
Global UpGameKeyEventHandler__sv_instance% = 0
Function UpGameKeyEventHandler__sget_instance%()
    UpGameKeyEventHandler__clinit()
    Return UpGameKeyEventHandler__sv_instance
    Return 0
End Function
Function UpGameKeyEventHandler__sset_instance%(v%)
    UpGameKeyEventHandler__clinit()
    UpGameKeyEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Global UpGameKeyEventHandler__sv_instanceArray% = 0
Function UpGameKeyEventHandler__sget_instanceArray%()
    UpGameKeyEventHandler__clinit()
    Return UpGameKeyEventHandler__sv_instanceArray
    Return 0
End Function
Function UpGameKeyEventHandler__sset_instanceArray%(v%)
    UpGameKeyEventHandler__clinit()
    UpGameKeyEventHandler__sv_instanceArray = v
    Return v
    Return 0
End Function
Function UpGameKeyEventHandler__clinit%()
    Local jt_0%
    If (UpGameKeyEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    UpGameKeyEventHandler__sinit = 1
    UpGameKeyEventHandlerBase__clinit()
    UpGameKeyEventHandler__sv_instance = UpGameKeyEventHandler__new_0()
    jt_0 = jr_newArray(6)
    jr_aput(jt_0, 0, UpGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 1, UpGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 2, UpGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 3, UpGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 4, UpGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 5, UpGameKeyEventHandlerBase__new_0())
    UpGameKeyEventHandler__sv_instanceArray = jt_0
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__initFields%(this%)
    UpGameKeyEventHandler__uset_playerInputIdFactory(this, LocalPlayerInputIdFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__s_getInstance_0%()
    UpGameKeyEventHandler__clinit()
    Return UpGameKeyEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__m_getInstanceForDevice_1__pI%(this%, p_deviceId%)
    Local l_deviceId%, l_playerInputId%
    l_deviceId = p_deviceId
    l_playerInputId = jm_getPlayerForDevice_1__hI(UpGameKeyEventHandler__uget_playerInputIdFactory(this), l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(UpGameKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__m_getInstanceForPlayer_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    Return jr_aget(UpGameKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__init_0%(this%)
    UpGameKeyEventHandlerBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpGameKeyEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__new_0%()
    Local this%
    UpGameKeyEventHandler__clinit()
    this = jnew(jcid_UpGameKeyEventHandler, jsize_UpGameKeyEventHandler)
    UpGameKeyEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpGameKeyEventHandler__m_removeAllListeners_0%(this%)
    Local l_index%, jfirst_N67439%
    UpGameKeyEventHandlerBase__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(UpGameKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67439 = 1
    Repeat
        If (Not jfirst_N67439) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67439 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeAllListeners_0(jr_aget(UpGameKeyEventHandler__sget_instanceArray(), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67640%
    l_eventListenerInterface = p_eventListenerInterface
    UpGameKeyEventHandlerBase__m_removeListenerSingleThreaded_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(UpGameKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67640 = 1
    Repeat
        If (Not jfirst_N67640) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67640 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface(jr_aget(UpGameKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpGameKeyEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67872%
    l_eventListenerInterface = p_eventListenerInterface
    UpGameKeyEventHandlerBase__m_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(UpGameKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67872 = 1
    Repeat
        If (Not jfirst_N67872) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67872 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListener_1__hO__xEventListenerInterface(jr_aget(UpGameKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

