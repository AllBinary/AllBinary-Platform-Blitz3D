; jpackage org.allbinary.game.input.event
; jclass PressGameKeyEventHandler extends BasicEventHandler
; jfield PressGameKeyEventHandler list
Global PressGameKeyEventHandler__sinit% = 0
Global PressGameKeyEventHandler__sv_instance% = 0
Function PressGameKeyEventHandler__sget_instance%()
    PressGameKeyEventHandler__clinit()
    Return PressGameKeyEventHandler__sv_instance
    Return 0
End Function
Function PressGameKeyEventHandler__sset_instance%(v%)
    PressGameKeyEventHandler__clinit()
    PressGameKeyEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function PressGameKeyEventHandler__clinit%()
    If (PressGameKeyEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    PressGameKeyEventHandler__sinit = 1
    BasicEventHandler__clinit()
    PressGameKeyEventHandler__sv_instance = PressGameKeyEventHandler__new_0()
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__initFields%(this%)
    PressGameKeyEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__s_getInstance_0%()
    PressGameKeyEventHandler__clinit()
    Return PressGameKeyEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressGameKeyEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__new_0%()
    Local this%
    PressGameKeyEventHandler__clinit()
    this = jnew(jcid_PressGameKeyEventHandler, jsize_PressGameKeyEventHandler)
    PressGameKeyEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PressGameKeyEventHandler__m_addListener_1__pO%(this%, p_playerGameInput%)
    Local l_playerGameInput%
    l_playerGameInput = p_playerGameInput
    If (jm_contains_1__hO__xPlayerGameInput(PressGameKeyEventHandler__uget_list(this), l_playerGameInput) = 0) Then
        jm_add_1__hO__xPlayerGameInput(PressGameKeyEventHandler__uget_list(this), l_playerGameInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(PressGameKeyEventHandler__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_removeAllListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(PressGameKeyEventHandler__uget_list(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N68945%, l_playerGameInput%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(PressGameKeyEventHandler__uget_list(this))
    jfirst_N68945 = 1
    Repeat
        jfirst_N68945 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_playerGameInput = jr_aget(jgetf_objectArray(PressGameKeyEventHandler__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onPressGameKeyEvent_1__hO__xGameKeyEvent(l_playerGameInput, l_eventObject)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_0 = (jexc <> 0)
        If jt_0 Then
            jt_0 = (jr_catch(jcid_Exception))
        EndIf
        If jt_0 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSOSU(PressGameKeyEventHandler__uget_logUtil(this), jgetf_EXCEPTION(PressGameKeyEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_fireEvent_1__hO__xAllBinaryEventObject(this, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PressGameKeyEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_pressGameKeyEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_pressGameKeyEventListenerInterface = (l_eventListenerInterface)
    jm_onPressGameKeyEvent_1__hO__xGameKeyEvent(l_pressGameKeyEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

