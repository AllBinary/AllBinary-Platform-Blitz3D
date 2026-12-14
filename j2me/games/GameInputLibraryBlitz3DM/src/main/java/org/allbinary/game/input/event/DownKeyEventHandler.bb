; jpackage org.allbinary.game.input.event
; jclass DownKeyEventHandler extends DownKeyEventHandlerBase
; jfield DownKeyEventHandler playerInputIdFactory
Global DownKeyEventHandler__sinit% = 0
Global DownKeyEventHandler__sv_instance% = 0
Function DownKeyEventHandler__sget_instance%()
    DownKeyEventHandler__clinit()
    Return DownKeyEventHandler__sv_instance
    Return 0
End Function
Function DownKeyEventHandler__sset_instance%(v%)
    DownKeyEventHandler__clinit()
    DownKeyEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Global DownKeyEventHandler__sv_instanceArray% = 0
Function DownKeyEventHandler__sget_instanceArray%()
    DownKeyEventHandler__clinit()
    Return DownKeyEventHandler__sv_instanceArray
    Return 0
End Function
Function DownKeyEventHandler__sset_instanceArray%(v%)
    DownKeyEventHandler__clinit()
    DownKeyEventHandler__sv_instanceArray = v
    Return v
    Return 0
End Function
Function DownKeyEventHandler__clinit%()
    Local jt_0%
    If (DownKeyEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    DownKeyEventHandler__sinit = 1
    DownKeyEventHandlerBase__clinit()
    DownKeyEventHandler__sv_instance = DownKeyEventHandler__new_0()
    jt_0 = jr_newArray(6)
    jr_aput(jt_0, 0, DownKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 1, DownKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 2, DownKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 3, DownKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 4, DownKeyEventHandlerBase__new_0())
    jr_aput(jt_0, 5, DownKeyEventHandlerBase__new_0())
    DownKeyEventHandler__sv_instanceArray = jt_0
    Return 0
    Return 0
End Function
Function DownKeyEventHandler__initFields%(this%)
    DownKeyEventHandler__uset_playerInputIdFactory(this, LocalPlayerInputIdFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandler__s_getInstance_0%()
    DownKeyEventHandler__clinit()
    Return DownKeyEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function DownKeyEventHandler__m_getInstanceForDevice_1__pI%(this%, p_deviceId%)
    Local l_deviceId%, l_playerInputId%
    l_deviceId = p_deviceId
    l_playerInputId = jm_getPlayerForDevice_1__hI(DownKeyEventHandler__uget_playerInputIdFactory(this), l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(DownKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function DownKeyEventHandler__m_getInstanceForPlayer_1__pI%(this%, p_playerInputId%)
    Local l_playerInputId%
    l_playerInputId = p_playerInputId
    Return jr_aget(DownKeyEventHandler__sget_instanceArray(), l_playerInputId)
    Return 0
    Return 0
End Function
Function DownKeyEventHandler__init_0%(this%)
    DownKeyEventHandlerBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownKeyEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function DownKeyEventHandler__new_0%()
    Local this%
    DownKeyEventHandler__clinit()
    this = jnew(jcid_DownKeyEventHandler, jsize_DownKeyEventHandler)
    DownKeyEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownKeyEventHandler__m_removeAllListeners_0%(this%)
    Local l_index%, jfirst_N67451%
    DownKeyEventHandlerBase__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(DownKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67451 = 1
    Repeat
        If (Not jfirst_N67451) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67451 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeAllListeners_0(jr_aget(DownKeyEventHandler__sget_instanceArray(), l_index))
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
Function DownKeyEventHandler__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67652%
    l_eventListenerInterface = p_eventListenerInterface
    DownKeyEventHandlerBase__m_removeListenerSingleThreaded_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(DownKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67652 = 1
    Repeat
        If (Not jfirst_N67652) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67652 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface(jr_aget(DownKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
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
Function DownKeyEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%, l_index%, jfirst_N67884%
    l_eventListenerInterface = p_eventListenerInterface
    DownKeyEventHandlerBase__m_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(DownKeyEventHandler__sget_instanceArray()) - 1)
    jfirst_N67884 = 1
    Repeat
        If (Not jfirst_N67884) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67884 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeListener_1__hO__xEventListenerInterface(jr_aget(DownKeyEventHandler__sget_instanceArray(), l_index), l_eventListenerInterface)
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

