; jpackage org.allbinary.view.event
; jclass ViewPositionEventHandler extends BasicEventHandler
; jfield ViewPositionEventHandler list
Global ViewPositionEventHandler__sinit% = 0
Global ViewPositionEventHandler__sv_SINGLETON% = 0
Function ViewPositionEventHandler__sget_SINGLETON%()
    ViewPositionEventHandler__clinit()
    Return ViewPositionEventHandler__sv_SINGLETON
    Return 0
End Function
Function ViewPositionEventHandler__sset_SINGLETON%(v%)
    ViewPositionEventHandler__clinit()
    ViewPositionEventHandler__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function ViewPositionEventHandler__clinit%()
    If (ViewPositionEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    ViewPositionEventHandler__sinit = 1
    BasicEventHandler__clinit()
    ViewPositionEventHandler__sv_SINGLETON = ViewPositionEventHandler__new_0()
    Return 0
    Return 0
End Function
Function ViewPositionEventHandler__initFields%(this%)
    ViewPositionEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ViewPositionEventHandler__s_getInstance_0%()
    ViewPositionEventHandler__clinit()
    Return ViewPositionEventHandler__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function ViewPositionEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewPositionEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function ViewPositionEventHandler__new_0%()
    Local this%
    ViewPositionEventHandler__clinit()
    this = jnew(jcid_ViewPositionEventHandler, jsize_ViewPositionEventHandler)
    ViewPositionEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewPositionEventHandler__m_addListener_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (jm_contains_1__hO__xAllBinaryLayer(ViewPositionEventHandler__uget_list(this), l_layerInterface) = 0) Then
        jm_add_1__hO__xAllBinaryLayer(ViewPositionEventHandler__uget_list(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ViewPositionEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(ViewPositionEventHandler__uget_list(this))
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
Function ViewPositionEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(ViewPositionEventHandler__uget_list(this), l_eventListenerInterface)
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
Function ViewPositionEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N69701%, l_layerInterface%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(ViewPositionEventHandler__uget_list(this))
    jfirst_N69701 = 1
    Repeat
        jfirst_N69701 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_layerInterface = jr_aget(jgetf_objectArray(ViewPositionEventHandler__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onChangeEvent_1__hO__xViewPositionEvent(l_layerInterface, l_eventObject)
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
            jm_put_4__hSOSU(ViewPositionEventHandler__uget_logUtil(this), jgetf_EXCEPTION(ViewPositionEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function ViewPositionEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_viewPositionEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_viewPositionEventListenerInterface = (l_eventListenerInterface)
    jm_onChangeEvent_1__hO__xViewPositionEvent(l_viewPositionEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

