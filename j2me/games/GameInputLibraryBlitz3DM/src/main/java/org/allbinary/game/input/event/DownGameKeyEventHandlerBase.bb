; jpackage org.allbinary.game.input.event
; jclass DownGameKeyEventHandlerBase extends BasicEventHandler
; jfield DownGameKeyEventHandlerBase list
Global DownGameKeyEventHandlerBase__sinit% = 0
Global DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS% = 0
Function DownGameKeyEventHandlerBase__sget_TOTAL_LISTENERS%()
    DownGameKeyEventHandlerBase__clinit()
    Return DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS
    Return 0
End Function
Function DownGameKeyEventHandlerBase__sset_TOTAL_LISTENERS%(v%)
    DownGameKeyEventHandlerBase__clinit()
    DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS = v
    Return v
    Return 0
End Function
Global DownGameKeyEventHandlerBase__sv_LISTENER_LABEL% = 0
Function DownGameKeyEventHandlerBase__sget_LISTENER_LABEL%()
    DownGameKeyEventHandlerBase__clinit()
    Return DownGameKeyEventHandlerBase__sv_LISTENER_LABEL
    Return 0
End Function
Function DownGameKeyEventHandlerBase__sset_LISTENER_LABEL%(v%)
    DownGameKeyEventHandlerBase__clinit()
    DownGameKeyEventHandlerBase__sv_LISTENER_LABEL = v
    Return v
    Return 0
End Function
Function DownGameKeyEventHandlerBase__clinit%()
    If (DownGameKeyEventHandlerBase__sinit <> 0) Then
        Return 0
    EndIf
    DownGameKeyEventHandlerBase__sinit = 1
    BasicEventHandler__clinit()
    DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS = jr_str(jls_d8372052baa080bf)
    DownGameKeyEventHandlerBase__sv_LISTENER_LABEL = jr_str(jls_d90c4a194b134202)
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandlerBase__initFields%(this%)
    DownGameKeyEventHandlerBase__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandlerBase__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownGameKeyEventHandlerBase__initFields(this)
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandlerBase__new_0%()
    Local this%
    DownGameKeyEventHandlerBase__clinit()
    this = jnew(jcid_DownGameKeyEventHandlerBase, jsize_DownGameKeyEventHandlerBase)
    DownGameKeyEventHandlerBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownGameKeyEventHandlerBase__m_addListener_1__pO%(this%, p_playerGameInput%)
    Local l_playerGameInput%
    l_playerGameInput = p_playerGameInput
    If (jm_contains_1__hO__xPlayerGameInput(DownGameKeyEventHandlerBase__uget_list(this), l_playerGameInput) = 0) Then
        jm_add_1__hO__xPlayerGameInput(DownGameKeyEventHandlerBase__uget_list(this), l_playerGameInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandlerBase__m_removeAllListeners_0%(this%)
    jm_clear_0(DownGameKeyEventHandlerBase__uget_list(this))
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
Function DownGameKeyEventHandlerBase__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(DownGameKeyEventHandlerBase__uget_list(this), l_eventListenerInterface)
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
Function DownGameKeyEventHandlerBase__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(DownGameKeyEventHandlerBase__uget_list(this), l_eventListenerInterface)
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
Function DownGameKeyEventHandlerBase__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N68254%, l_playerGameInput%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(DownGameKeyEventHandlerBase__uget_list(this))
    jfirst_N68254 = 1
    Repeat
        jfirst_N68254 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_playerGameInput = jr_aget(jgetf_objectArray(DownGameKeyEventHandlerBase__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onDownGameKeyEvent_1__hO__xGameKeyEvent(l_playerGameInput, l_eventObject)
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
            jm_put_4__hSOSU(DownGameKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(DownGameKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function DownGameKeyEventHandlerBase__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_downGameKeyEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_downGameKeyEventListenerInterface = l_eventListenerInterface
    jm_onDownGameKeyEvent_1__hO__xGameKeyEvent(l_downGameKeyEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownGameKeyEventHandlerBase__m_toString_0%(this%)
    Local l_stringBuffer%, l_eventListenerInterface%, l_size%, l_index%, jt_0%, l_e%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BasicEventHandler__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, DownGameKeyEventHandlerBase__sget_TOTAL_LISTENERS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(DownGameKeyEventHandlerBase__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_eventListenerInterface = 0
    l_size = jm_size_0(DownGameKeyEventHandlerBase__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    While (l_index < l_size)
        Repeat
            l_eventListenerInterface = jm_get_1__hI(DownGameKeyEventHandlerBase__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, DownGameKeyEventHandlerBase__sget_LISTENER_LABEL())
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
            jm_put_4__hSOSU(DownGameKeyEventHandlerBase__uget_logUtil(this), jgetf_EXCEPTION(DownGameKeyEventHandlerBase__uget_commonStrings(this)), this, jgetf_TOSTRING(DownGameKeyEventHandlerBase__uget_commonStrings(this)), l_e)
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
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_d8372052baa080bf " Total PlayerGameInput Listeners: "
; jstr jls_d90c4a194b134202 " PlayerGameInput Listener: "

