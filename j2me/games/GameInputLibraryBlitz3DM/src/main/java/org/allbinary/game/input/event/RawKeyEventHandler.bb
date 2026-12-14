; jpackage org.allbinary.game.input.event
; jclass RawKeyEventHandler extends Object
; jfield RawKeyEventHandler logUtil eventListenerInterfaceList
Global RawKeyEventHandler__sinit% = 0
Global RawKeyEventHandler__sv_instance% = 0
Function RawKeyEventHandler__sget_instance%()
    RawKeyEventHandler__clinit()
    Return RawKeyEventHandler__sv_instance
    Return 0
End Function
Function RawKeyEventHandler__sset_instance%(v%)
    RawKeyEventHandler__clinit()
    RawKeyEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Global RawKeyEventHandler__sv_TOTAL_LISTENERS% = 0
Function RawKeyEventHandler__sget_TOTAL_LISTENERS%()
    RawKeyEventHandler__clinit()
    Return RawKeyEventHandler__sv_TOTAL_LISTENERS
    Return 0
End Function
Function RawKeyEventHandler__sset_TOTAL_LISTENERS%(v%)
    RawKeyEventHandler__clinit()
    RawKeyEventHandler__sv_TOTAL_LISTENERS = v
    Return v
    Return 0
End Function
Global RawKeyEventHandler__sv_LISTENER_LABEL% = 0
Function RawKeyEventHandler__sget_LISTENER_LABEL%()
    RawKeyEventHandler__clinit()
    Return RawKeyEventHandler__sv_LISTENER_LABEL
    Return 0
End Function
Function RawKeyEventHandler__sset_LISTENER_LABEL%(v%)
    RawKeyEventHandler__clinit()
    RawKeyEventHandler__sv_LISTENER_LABEL = v
    Return v
    Return 0
End Function
Function RawKeyEventHandler__clinit%()
    If (RawKeyEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    RawKeyEventHandler__sinit = 1
    Object__clinit()
    RawKeyEventHandler__sv_instance = RawKeyEventHandler__new_0()
    RawKeyEventHandler__sv_TOTAL_LISTENERS = jr_str(jls_f4ad4d160800ff58)
    RawKeyEventHandler__sv_LISTENER_LABEL = jr_str(jls_fa7c998954452c4d)
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__initFields%(this%)
    RawKeyEventHandler__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__s_getInstance_0%()
    RawKeyEventHandler__clinit()
    Return RawKeyEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RawKeyEventHandler__initFields(this)
    RawKeyEventHandler__uset_eventListenerInterfaceList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__new_0%()
    Local this%
    RawKeyEventHandler__clinit()
    this = jnew(jcid_RawKeyEventHandler, jsize_RawKeyEventHandler)
    RawKeyEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RawKeyEventHandler__m_removeAllListeners_0%(this%)
    RawKeyEventHandler__uset_eventListenerInterfaceList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__m_addListeners_1__pO%(this%, p_vector%)
    Local l_vector%, l_eventListenerInterface%, l_size%, l_index%, jfirst_N68223%
    l_vector = p_vector
    l_eventListenerInterface = 0
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68223 = 1
    Repeat
        If (Not jfirst_N68223) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68223 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_eventListenerInterface = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addListener_1__hO__xRawKeyEventListener(this, l_eventListenerInterface)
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
Function RawKeyEventHandler__m_addListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    If (jm_contains_1__hO__xRawKeyEventListener(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface) = 0) Then
        jm_add_1__hO__xRawKeyEventListener(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__m_addListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    If (jm_contains_1__hO__xRawKeyEventListener(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface) = 0) Then
        jm_add_1__hO__xRawKeyEventListener(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__m_removeListenerSingleThreaded_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xRawKeyEventListener(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xRawKeyEventListener(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_eventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__m_fireEvent_3__pIIZ%(this%, p_keyCode%, p_deviceId%, p_repeated%)
    Local l_keyCode%, l_deviceId%, l_repeated%, l_eventListenerInterface%, l_index%, jt_0%, l_e%
    Local l_commonStrings%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    l_repeated = p_repeated
    l_eventListenerInterface = 0
    l_index = 0
    While (l_index < jm_size_0(RawKeyEventHandler__uget_eventListenerInterfaceList(this)))
        Repeat
            l_eventListenerInterface = jm_get_1__hI(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_process_4__hIIZO__xint_int_boolean_RawKeyEventListener(this, l_keyCode, l_deviceId, l_repeated, l_eventListenerInterface)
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
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_4__hSOSU(RawKeyEventHandler__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function RawKeyEventHandler__m_process_4__pIIZO%(this%, p_keyCode%, p_deviceId%, p_repeated%, p_eventListenerInterface%)
    Local l_keyCode%, l_deviceId%, l_repeated%, l_eventListenerInterface%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    l_repeated = p_repeated
    l_eventListenerInterface = p_eventListenerInterface
    jm_onEventRaw_3__hIIZ(l_eventListenerInterface, l_keyCode, l_deviceId, l_repeated)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__m_getEventListenerInterfaceListP_0%(this%)
    Return RawKeyEventHandler__uget_eventListenerInterfaceList(this)
    Return 0
    Return 0
End Function
Function RawKeyEventHandler__m_toString_0%(this%)
    Local l_stringBuffer%, l_eventListenerInterface%, l_index%, jt_0%, l_e%, l_commonStrings%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, RawKeyEventHandler__sget_TOTAL_LISTENERS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(RawKeyEventHandler__uget_eventListenerInterfaceList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_eventListenerInterface = 0
    l_index = 0
    While (l_index < jm_size_0(RawKeyEventHandler__uget_eventListenerInterfaceList(this)))
        Repeat
            l_eventListenerInterface = jm_get_1__hI(RawKeyEventHandler__uget_eventListenerInterfaceList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, RawKeyEventHandler__sget_LISTENER_LABEL())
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
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_4__hSOSU(RawKeyEventHandler__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_TOSTRING(l_commonStrings), l_e)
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
; jstr jls_f4ad4d160800ff58 "Total Listeners: "
; jstr jls_fa7c998954452c4d " Listener: "

