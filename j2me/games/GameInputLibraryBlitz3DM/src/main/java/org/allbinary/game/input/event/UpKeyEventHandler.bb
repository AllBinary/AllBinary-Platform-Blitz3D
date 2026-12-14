; jpackage org.allbinary.game.input.event
; jclass UpKeyEventHandler extends UpKeyEventHandlerBase
; jfield UpKeyEventHandler playerInputIdFactory
Global UpKeyEventHandler__sinit% = 0
Global UpKeyEventHandler__sv_instance% = 0
Function UpKeyEventHandler__sget_instance%()
    UpKeyEventHandler__clinit()
    Return UpKeyEventHandler__sv_instance
    Return 0
End Function
Function UpKeyEventHandler__sset_instance%(v%)
    UpKeyEventHandler__clinit()
    UpKeyEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Global UpKeyEventHandler__sv_instanceArray% = 0
Function UpKeyEventHandler__sget_instanceArray%()
    UpKeyEventHandler__clinit()
    Return UpKeyEventHandler__sv_instanceArray
    Return 0
End Function
Function UpKeyEventHandler__sset_instanceArray%(v%)
    UpKeyEventHandler__clinit()
    UpKeyEventHandler__sv_instanceArray = v
    Return v
    Return 0
End Function
Function UpKeyEventHandler__clinit%()
    Local jt_0%
    If (UpKeyEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    UpKeyEventHandler__sinit = 1
    UpKeyEventHandlerBase__clinit()
    UpKeyEventHandler__sv_instance = UpKeyEventHandler__new_0()
    jt_0 = jr_newArray(6)
    jr_aput(jt_0, 0, UpKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 1, UpKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 2, UpKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 3, UpKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 4, UpKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 5, UpKeyEventHandlerBase__new_0())
    UpKeyEventHandler__sv_instanceArray = jt_0
    Return 0
    Return 0
End Function
Function UpKeyEventHandler__initFields%(this%)
    UpKeyEventHandler__uset_playerInputIdFactory(this, LocalPlayerInputIdFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpKeyEventHandler__s_getInstance_0%()
    UpKeyEventHandler__clinit()
    Return UpKeyEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function UpKeyEventHandler__m_getInstanceForDevice_1__pI%(this%, p_deviceId%)
    Local l_deviceId%, l_playerInputId%
    l_deviceId = p_deviceId
    l_playerInputId = jm_getPlayerForDevice_1__hI(UpKeyEventHandler__uget_playerInputIdFactory(this), l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(UpKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function UpKeyEventHandler__m_getInstanceForPlayer_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    Return jr_aget(UpKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function UpKeyEventHandler__init_0%(this%)
    UpKeyEventHandlerBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpKeyEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function UpKeyEventHandler__new_0%()
    Local this%
    UpKeyEventHandler__clinit()
    this = jnew(jcid_UpKeyEventHandler, jsize_UpKeyEventHandler)
    UpKeyEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpKeyEventHandler__m_removeAllListeners_0%(this%)
    Local l_index%, jfirst_N67439%
    UpKeyEventHandlerBase__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(UpKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67439 = 1
    Repeat
        If (Not jfirst_N67439) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67439 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeAllListeners_0(jr_aget(UpKeyEventHandler__sget_instanceArray(), l_index))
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
Function UpKeyEventHandler__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67640%
    l_eventListenerInterface = p_eventListenerInterface
    UpKeyEventHandlerBase__m_removeListenerSingleThreaded_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(UpKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67640 = 1
    Repeat
        If (Not jfirst_N67640) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67640 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface(jr_aget(UpKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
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
Function UpKeyEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67872%
    l_eventListenerInterface = p_eventListenerInterface
    UpKeyEventHandlerBase__m_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(UpKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67872 = 1
    Repeat
        If (Not jfirst_N67872) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67872 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListener_1__hO__xEventListenerInterface(jr_aget(UpKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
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

