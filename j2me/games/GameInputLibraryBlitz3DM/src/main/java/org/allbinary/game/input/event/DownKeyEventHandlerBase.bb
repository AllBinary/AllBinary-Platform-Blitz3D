; jpackage org.allbinary.game.input.event
; jclass DownKeyEventHandlerBase extends BasicEventHandler
; jfield DownKeyEventHandlerBase list
Global DownKeyEventHandlerBase__sinit% = 0
Global DownKeyEventHandlerBase__sv_TOTAL_LISTENERS% = 0
Function DownKeyEventHandlerBase__sget_TOTAL_LISTENERS%()
    DownKeyEventHandlerBase__clinit()
    Return DownKeyEventHandlerBase__sv_TOTAL_LISTENERS
    Return 0
End Function
Function DownKeyEventHandlerBase__sset_TOTAL_LISTENERS%(v%)
    DownKeyEventHandlerBase__clinit()
    DownKeyEventHandlerBase__sv_TOTAL_LISTENERS = v
    Return v
    Return 0
End Function
Global DownKeyEventHandlerBase__sv_LISTENER_LABEL% = 0
Function DownKeyEventHandlerBase__sget_LISTENER_LABEL%()
    DownKeyEventHandlerBase__clinit()
    Return DownKeyEventHandlerBase__sv_LISTENER_LABEL
    Return 0
End Function
Function DownKeyEventHandlerBase__sset_LISTENER_LABEL%(v%)
    DownKeyEventHandlerBase__clinit()
    DownKeyEventHandlerBase__sv_LISTENER_LABEL = v
    Return v
    Return 0
End Function
Function DownKeyEventHandlerBase__clinit%()
    If (DownKeyEventHandlerBase__sinit <> 0) Then
        Return 0
    EndIf
    DownKeyEventHandlerBase__sinit = 1
    BasicEventHandler__clinit()
    DownKeyEventHandlerBase__sv_TOTAL_LISTENERS = jr_str(jls_d8372052baa080bf)
    DownKeyEventHandlerBase__sv_LISTENER_LABEL = jr_str(jls_d90c4a194b134202)
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__initFields%(this%)
    DownKeyEventHandlerBase__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownKeyEventHandlerBase__initFields(this)
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__new_0%()
    Local this%
    DownKeyEventHandlerBase__clinit()
    this = jnew(jcid_DownKeyEventHandlerBase, jsize_DownKeyEventHandlerBase)
    DownKeyEventHandlerBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownKeyEventHandlerBase__m_addListener_1__pO%(this%, p_playerGameInput%)
    Local l_playerGameInput%
    l_playerGameInput = p_playerGameInput
    If (jm_contains_1__hO__xPlayerGameInput(DownKeyEventHandlerBase__uget_list(this), l_playerGameInput) = 0) Then
        jm_add_1__hO__xPlayerGameInput(DownKeyEventHandlerBase__uget_list(this), l_playerGameInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__m_removeAllListeners_0%(this%)
    jm_clear_0(DownKeyEventHandlerBase__uget_list(this))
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
Function DownKeyEventHandlerBase__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(DownKeyEventHandlerBase__uget_list(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__m_removeListenerSingleThreaded_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(DownKeyEventHandlerBase__uget_list(this), l_eventListenerInterface)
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
Function DownKeyEventHandlerBase__m_fireEventI_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N68394%, l_playerGameInput%, jt_0%, l_e%, l_eventListenerInterface%
    Local jt_1%
    l_eventObject = p_eventObject
    l_index = jm_size_0(DownKeyEventHandlerBase__uget_list(this))
    jfirst_N68394 = 1
    Repeat
        jfirst_N68394 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_playerGameInput = jr_aget(jgetf_objectArray(DownKeyEventHandlerBase__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onDownKey_1__hO__xInteger(l_playerGameInput, l_eventObject)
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
            jm_put_4__hSOSU(DownKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(DownKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
    l_index = 0
    l_eventListenerInterface = 0
    While (l_index < jm_size_0(DownKeyEventHandlerBase__uget_eventListenerInterfaceList(this)))
        Repeat
            l_eventListenerInterface = jm_get_1__hI(DownKeyEventHandlerBase__uget_eventListenerInterfaceList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processI_2__hOO__xInteger_EventListenerInterface(this, l_eventObject, l_eventListenerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSOSU(DownKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(DownKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__m_fireEventForGameKeyEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_size%, l_index%, jfirst_N69144%, l_playerGameInput%, jt_0%, l_e%
    Local l_eventListenerInterface%, jt_1%
    l_eventObject = p_eventObject
    l_size = jm_size_0(DownKeyEventHandlerBase__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = l_size
    jfirst_N69144 = 1
    Repeat
        jfirst_N69144 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_playerGameInput = jr_aget(jgetf_objectArray(DownKeyEventHandlerBase__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onDownKeyEvent_1__hO__xGameKeyEvent(l_playerGameInput, l_eventObject)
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
            jm_put_4__hSOSU(DownKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(DownKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
    l_index = 0
    l_eventListenerInterface = 0
    While (l_index < jm_size_0(DownKeyEventHandlerBase__uget_eventListenerInterfaceList(this)))
        Repeat
            l_eventListenerInterface = jm_get_1__hI(DownKeyEventHandlerBase__uget_eventListenerInterfaceList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processEvent_2__hOO__xGameKeyEvent_EventListenerInterface(this, l_eventObject, l_eventListenerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSOSU(DownKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(DownKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__m_processI_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_downKeyEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_downKeyEventListenerInterface = l_eventListenerInterface
    jm_onDownKey_1__hO__xInteger(l_downKeyEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__m_processEvent_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_downKeyEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_downKeyEventListenerInterface = l_eventListenerInterface
    jm_onDownKeyEvent_1__hO__xGameKeyEvent(l_downKeyEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownKeyEventHandlerBase__m_toString_0%(this%)
    Local l_stringBuffer%, l_eventListenerInterface%, l_index%, jfirst_N70442%, jt_0%, l_e%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BasicEventHandler__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DownKeyEventHandlerBase__sget_TOTAL_LISTENERS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(DownKeyEventHandlerBase__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_eventListenerInterface = 0
    l_index = 0
    jfirst_N70442 = 1
    Repeat
        If (Not jfirst_N70442) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70442 = 0
        If (Not (l_index < jm_size_0(DownKeyEventHandlerBase__uget_list(this)))) Then
            Exit
        EndIf
        Repeat
            l_eventListenerInterface = jm_get_1__hI(DownKeyEventHandlerBase__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, DownKeyEventHandlerBase__sget_LISTENER_LABEL())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_eventListenerInterface))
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
            jm_put_4__hSOSU(DownKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(DownKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_TOSTRING(DownKeyEventHandlerBase__uget_commonStrings(this)), l_e)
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
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_d8372052baa080bf " Total PlayerGameInput Listeners: "
; jstr jls_d90c4a194b134202 " PlayerGameInput Listener: "

