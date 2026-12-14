; jpackage org.allbinary.android.input.motion.event
; jclass AnalogControllerConfigurationEventHandler extends BasicEventHandler
; jfield AnalogControllerConfigurationEventHandler list
Global AnalogControllerConfigurationEventHandler__sinit% = 0
Global AnalogControllerConfigurationEventHandler__sv_instance% = 0
Function AnalogControllerConfigurationEventHandler__sget_instance%()
    AnalogControllerConfigurationEventHandler__clinit()
    Return AnalogControllerConfigurationEventHandler__sv_instance
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__sset_instance%(v%)
    AnalogControllerConfigurationEventHandler__clinit()
    AnalogControllerConfigurationEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__clinit%()
    If (AnalogControllerConfigurationEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationEventHandler__sinit = 1
    BasicEventHandler__clinit()
    AnalogControllerConfigurationEventHandler__sv_instance = AnalogControllerConfigurationEventHandler__new_0()
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__initFields%(this%)
    AnalogControllerConfigurationEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__s_getInstance_0%()
    AnalogControllerConfigurationEventHandler__clinit()
    Return AnalogControllerConfigurationEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnalogControllerConfigurationEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__new_0%()
    Local this%
    AnalogControllerConfigurationEventHandler__clinit()
    this = jnew(jcid_AnalogControllerConfigurationEventHandler, jsize_AnalogControllerConfigurationEventHandler)
    AnalogControllerConfigurationEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__m_addListener_1__pO%(this%, p_analogControllerConfigurationEventListenerInterface%)
    Local l_analogControllerConfigurationEventListenerInterface%
    l_analogControllerConfigurationEventListenerInterface = p_analogControllerConfigurationEventListenerInterface
    If (jm_contains_1__hO__xAnalogControllerConfigurationEventListenerInterface(AnalogControllerConfigurationEventHandler__uget_list(this), l_analogControllerConfigurationEventListenerInterface) = 0) Then
        jm_add_1__hO__xAnalogControllerConfigurationEventListenerInterface(AnalogControllerConfigurationEventHandler__uget_list(this), l_analogControllerConfigurationEventListenerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AnalogControllerConfigurationEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(AnalogControllerConfigurationEventHandler__uget_list(this))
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
Function AnalogControllerConfigurationEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(AnalogControllerConfigurationEventHandler__uget_list(this), l_eventListenerInterface)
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
Function AnalogControllerConfigurationEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N67668%, l_playerGameInput%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(AnalogControllerConfigurationEventHandler__uget_list(this))
    jfirst_N67668 = 1
    Repeat
        jfirst_N67668 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_playerGameInput = jr_aget(jgetf_objectArray(AnalogControllerConfigurationEventHandler__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onAnalogControllerConfigurationEvent_1__hO__xAnalogControllerConfigurationEvent(l_playerGameInput, l_eventObject)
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
            jm_put_4__hSOSU(AnalogControllerConfigurationEventHandler__uget_logUtil(this), jgetf_EXCEPTION(AnalogControllerConfigurationEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function AnalogControllerConfigurationEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_analogControllerConfigurationEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_analogControllerConfigurationEventListenerInterface = (l_eventListenerInterface)
    jm_onAnalogControllerConfigurationEvent_1__hO__xAnalogControllerConfigurationEvent(l_analogControllerConfigurationEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

