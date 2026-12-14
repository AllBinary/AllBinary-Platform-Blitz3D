; jpackage org.allbinary.game.input.event
; jclass DownGameKeyEventHandler extends DownGameKeyEventHandlerBase
; jfield DownGameKeyEventHandler playerInputIdFactory
Global DownGameKeyEventHandler__sinit% = 0
Global DownGameKeyEventHandler__sv_instance% = 0
Function DownGameKeyEventHandler__sget_instance%()
    DownGameKeyEventHandler__clinit()
    Return DownGameKeyEventHandler__sv_instance
    Return 0
End Function
Function DownGameKeyEventHandler__sset_instance%(v%)
    DownGameKeyEventHandler__clinit()
    DownGameKeyEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Global DownGameKeyEventHandler__sv_instanceArray% = 0
Function DownGameKeyEventHandler__sget_instanceArray%()
    DownGameKeyEventHandler__clinit()
    Return DownGameKeyEventHandler__sv_instanceArray
    Return 0
End Function
Function DownGameKeyEventHandler__sset_instanceArray%(v%)
    DownGameKeyEventHandler__clinit()
    DownGameKeyEventHandler__sv_instanceArray = v
    Return v
    Return 0
End Function
Function DownGameKeyEventHandler__clinit%()
    Local jt_0%
    If (DownGameKeyEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    DownGameKeyEventHandler__sinit = 1
    DownGameKeyEventHandlerBase__clinit()
    DownGameKeyEventHandler__sv_instance = DownGameKeyEventHandler__new_0()
    jt_0 = jr_newArray(6)
    jr_aput(jt_0, 0, DownGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 1, DownGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 2, DownGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 3, DownGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 4, DownGameKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 5, DownGameKeyEventHandlerBase__new_0())
    DownGameKeyEventHandler__sv_instanceArray = jt_0
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandler__initFields%(this%)
    DownGameKeyEventHandler__uset_playerInputIdFactory(this, LocalPlayerInputIdFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandler__s_getInstance_0%()
    DownGameKeyEventHandler__clinit()
    Return DownGameKeyEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandler__m_getInstanceForDevice_1__pI%(this%, p_deviceId%)
    Local l_deviceId%, l_playerInputId%
    l_deviceId = p_deviceId
    l_playerInputId = jm_getPlayerForDevice_1__hI(DownGameKeyEventHandler__uget_playerInputIdFactory(this), l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(DownGameKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandler__m_getInstanceForPlayer_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    Return jr_aget(DownGameKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandler__init_0%(this%)
    DownGameKeyEventHandlerBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownGameKeyEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandler__new_0%()
    Local this%
    DownGameKeyEventHandler__clinit()
    this = jnew(jcid_DownGameKeyEventHandler, jsize_DownGameKeyEventHandler)
    DownGameKeyEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownGameKeyEventHandler__m_removeAllListeners_0%(this%)
    Local l_index%, jfirst_N67439%
    DownGameKeyEventHandlerBase__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(DownGameKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67439 = 1
    Repeat
        If (Not jfirst_N67439) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67439 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeAllListeners_0(jr_aget(DownGameKeyEventHandler__sget_instanceArray(), l_index))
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
Function DownGameKeyEventHandler__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67640%
    l_eventListenerInterface = p_eventListenerInterface
    DownGameKeyEventHandlerBase__m_removeListenerSingleThreaded_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(DownGameKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67640 = 1
    Repeat
        If (Not jfirst_N67640) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67640 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface(jr_aget(DownGameKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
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
Function DownGameKeyEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67872%
    l_eventListenerInterface = p_eventListenerInterface
    DownGameKeyEventHandlerBase__m_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(DownGameKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67872 = 1
    Repeat
        If (Not jfirst_N67872) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67872 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListener_1__hO__xEventListenerInterface(jr_aget(DownGameKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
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

