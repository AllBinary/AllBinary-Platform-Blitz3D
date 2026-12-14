; jpackage org.allbinary.game.input.event
; jclass UpKeyEventHandlerBase extends BasicEventHandler
; jfield UpKeyEventHandlerBase list
Global UpKeyEventHandlerBase__sinit% = 0
Global UpKeyEventHandlerBase__sv_TOTAL_LISTENERS% = 0
Function UpKeyEventHandlerBase__sget_TOTAL_LISTENERS%()
    UpKeyEventHandlerBase__clinit()
    Return UpKeyEventHandlerBase__sv_TOTAL_LISTENERS
    Return 0
End Function
Function UpKeyEventHandlerBase__sset_TOTAL_LISTENERS%(v%)
    UpKeyEventHandlerBase__clinit()
    UpKeyEventHandlerBase__sv_TOTAL_LISTENERS = v
    Return v
    Return 0
End Function
Global UpKeyEventHandlerBase__sv_LISTENER_LABEL% = 0
Function UpKeyEventHandlerBase__sget_LISTENER_LABEL%()
    UpKeyEventHandlerBase__clinit()
    Return UpKeyEventHandlerBase__sv_LISTENER_LABEL
    Return 0
End Function
Function UpKeyEventHandlerBase__sset_LISTENER_LABEL%(v%)
    UpKeyEventHandlerBase__clinit()
    UpKeyEventHandlerBase__sv_LISTENER_LABEL = v
    Return v
    Return 0
End Function
Function UpKeyEventHandlerBase__clinit%()
    If (UpKeyEventHandlerBase__sinit <> 0) Then
        Return 0
    EndIf
    UpKeyEventHandlerBase__sinit = 1
    BasicEventHandler__clinit()
    UpKeyEventHandlerBase__sv_TOTAL_LISTENERS = jr_str(jls_d8372052baa080bf)
    UpKeyEventHandlerBase__sv_LISTENER_LABEL = jr_str(jls_d90c4a194b134202)
    Return 0
    Return 0
End Function
Function UpKeyEventHandlerBase__initFields%(this%)
    UpKeyEventHandlerBase__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpKeyEventHandlerBase__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpKeyEventHandlerBase__initFields(this)
    Return 0
    Return 0
End Function
Function UpKeyEventHandlerBase__new_0%()
    Local this%
    UpKeyEventHandlerBase__clinit()
    this = jnew(jcid_UpKeyEventHandlerBase, jsize_UpKeyEventHandlerBase)
    UpKeyEventHandlerBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpKeyEventHandlerBase__m_addListener_1__pO%(this%, p_playerGameInput%)
    Local l_playerGameInput%
    l_playerGameInput = p_playerGameInput
    If (jm_contains_1__hO__xPlayerGameInput(UpKeyEventHandlerBase__uget_list(this), l_playerGameInput) = 0) Then
        jm_add_1__hO__xPlayerGameInput(UpKeyEventHandlerBase__uget_list(this), l_playerGameInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UpKeyEventHandlerBase__m_removeAllListeners_0%(this%)
    jm_clear_0(UpKeyEventHandlerBase__uget_list(this))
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
Function UpKeyEventHandlerBase__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(UpKeyEventHandlerBase__uget_list(this), l_eventListenerInterface)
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
Function UpKeyEventHandlerBase__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(UpKeyEventHandlerBase__uget_list(this), l_eventListenerInterface)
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
Function UpKeyEventHandlerBase__m_fireEventForInteger_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N68218%, l_playerGameInput%, jt_0%, l_e%, l_eventListenerInterface%
    Local jt_1%
    l_eventObject = p_eventObject
    l_index = jm_size_0(UpKeyEventHandlerBase__uget_list(this))
    jfirst_N68218 = 1
    Repeat
        jfirst_N68218 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_playerGameInput = jr_aget(jgetf_objectArray(UpKeyEventHandlerBase__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onUpKeyEvent_1__hO__xInteger(l_playerGameInput, l_eventObject)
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
            jm_put_4__hSOSU(UpKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(UpKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
    While (l_index < jm_size_0(UpKeyEventHandlerBase__uget_eventListenerInterfaceList(this)))
        Repeat
            l_eventListenerInterface = jm_get_1__hI(UpKeyEventHandlerBase__uget_eventListenerInterfaceList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processForInteger_2__hOO__xInteger_EventListenerInterface(this, l_eventObject, l_eventListenerInterface)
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
            jm_put_4__hSOSU(UpKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(UpKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function UpKeyEventHandlerBase__m_processForInteger_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_upKeyEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_upKeyEventListenerInterface = l_eventListenerInterface
    jm_onUpKeyEvent_1__hO__xInteger(l_upKeyEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpKeyEventHandlerBase__m_toString_0%(this%)
    Local l_stringBuffer%, l_index%, jfirst_N69328%, l_eventListenerInterface%, jt_0%, l_e%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BasicEventHandler__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UpKeyEventHandlerBase__sget_TOTAL_LISTENERS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(UpKeyEventHandlerBase__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69328 = 1
    Repeat
        If (Not jfirst_N69328) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69328 = 0
        If (Not (l_index < jm_size_0(UpKeyEventHandlerBase__uget_list(this)))) Then
            Exit
        EndIf
        Repeat
            l_eventListenerInterface = jm_get_1__hI(UpKeyEventHandlerBase__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, UpKeyEventHandlerBase__sget_LISTENER_LABEL())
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
            jm_put_4__hSOSU(UpKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(UpKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_TOSTRING(UpKeyEventHandlerBase__uget_commonStrings(this)), l_e)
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

