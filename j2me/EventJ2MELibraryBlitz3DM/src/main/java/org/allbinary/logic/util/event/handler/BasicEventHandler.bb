; jpackage org.allbinary.logic.util.event.handler
; jclass BasicEventHandler extends Object implements BasicEventHandlerInterface
; jfield BasicEventHandler logUtil commonStrings eventStrings eventListenerInterfaceList
Global BasicEventHandler__sinit% = 0
Function BasicEventHandler__clinit%()
    If (BasicEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicEventHandler__initFields%(this%)
    BasicEventHandler__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__uset_eventStrings(this, EventStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicEventHandler__initFields(this)
    BasicEventHandler__uset_eventListenerInterfaceList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__new_0%()
    Local this%
    BasicEventHandler__clinit()
    this = jnew(jcid_BasicEventHandler, jsize_BasicEventHandler)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicEventHandler__m_removeAllListeners_0%(this%)
    BasicEventHandler__uset_eventListenerInterfaceList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__m_addListeners_1__pO%(this%, p_vector%)
    Local l_vector%, l_eventListenerInterface%, l_size%, l_index%, jfirst_N68515%
    l_vector = p_vector
    l_eventListenerInterface = 0
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68515 = 1
    Repeat
        If (Not jfirst_N68515) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68515 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_eventListenerInterface = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addListenerInterface_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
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
Function BasicEventHandler__m_removeListeners_1__pO%(this%, p_vector%)
    Local l_vector%, l_eventListenerInterface%, l_size%, l_index%, jfirst_N68815%
    l_vector = p_vector
    l_eventListenerInterface = 0
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68815 = 1
    Repeat
        If (Not jfirst_N68815) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68815 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_eventListenerInterface = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeListener_1__hO__xEventListenerInterface(this, l_eventListenerInterface)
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
Function BasicEventHandler__m_addListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    If (jm_contains_1__hO__xEventListenerInterface(BasicEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface) = 0) Then
        jm_add_1__hO__xEventListenerInterface(BasicEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__m_addListenerInterface_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    If (jm_contains_1__hO__xEventListenerInterface(BasicEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface) = 0) Then
        jm_add_1__hO__xEventListenerInterface(BasicEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(BasicEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(BasicEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_eventListenerInterface%, l_index%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_eventListenerInterface = 0
    l_index = 0
    While (l_index < jm_size_0(BasicEventHandler__uget_eventListenerInterfaceList(this)))
        Repeat
            l_eventListenerInterface = jm_get_1__hI(BasicEventHandler__uget_eventListenerInterfaceList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_process_2__hOO__xAllBinaryEventObject_EventListenerInterface(this, l_eventObject, l_eventListenerInterface)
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
            jm_put_4__hSOSU(BasicEventHandler__uget_logUtil(this), jgetf_EXCEPTION(BasicEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(BasicEventHandler__uget_eventStrings(this)), l_e)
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
Function BasicEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    jm_onEvent_1__hO__xAllBinaryEventObject(l_eventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicEventHandler__m_getEventListenerInterfaceListP_0%(this%)
    Return BasicEventHandler__uget_eventListenerInterfaceList(this)
    Return 0
    Return 0
End Function
Function BasicEventHandler__m_toString_0%(this%)
    Local l_stringBuffer%, l_eventListenerInterface%, l_index%, jt_0%, l_e%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TOTAL_LISTENERS(BasicEventHandler__uget_eventStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(BasicEventHandler__uget_eventListenerInterfaceList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_eventListenerInterface = 0
    l_index = 0
    While (l_index < jm_size_0(BasicEventHandler__uget_eventListenerInterfaceList(this)))
        Repeat
            l_eventListenerInterface = jm_get_1__hI(BasicEventHandler__uget_eventListenerInterfaceList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_LISTENER_LABEL(BasicEventHandler__uget_eventStrings(this)))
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
            jm_put_4__hSOSU(BasicEventHandler__uget_logUtil(this), jgetf_EXCEPTION(BasicEventHandler__uget_commonStrings(this)), this, jgetf_TOSTRING(BasicEventHandler__uget_commonStrings(this)), l_e)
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

