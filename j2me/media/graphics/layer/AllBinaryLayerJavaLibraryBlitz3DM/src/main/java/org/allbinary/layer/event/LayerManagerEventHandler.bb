; jpackage org.allbinary.layer.event
; jclass LayerManagerEventHandler extends BasicEventHandler
; jfield LayerManagerEventHandler list CREATE DELETE
Global LayerManagerEventHandler__sinit% = 0
Global LayerManagerEventHandler__sv_instance% = 0
Function LayerManagerEventHandler__sget_instance%()
    LayerManagerEventHandler__clinit()
    Return LayerManagerEventHandler__sv_instance
    Return 0
End Function
Function LayerManagerEventHandler__sset_instance%(v%)
    LayerManagerEventHandler__clinit()
    LayerManagerEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function LayerManagerEventHandler__clinit%()
    If (LayerManagerEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    LayerManagerEventHandler__sinit = 1
    BasicEventHandler__clinit()
    LayerManagerEventHandler__sv_instance = LayerManagerEventHandler__new_0()
    Return 0
    Return 0
End Function
Function LayerManagerEventHandler__initFields%(this%)
    LayerManagerEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerEventHandler__uset_CREATE(this, jr_str(jls_686e697538050e46))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerEventHandler__uset_DELETE(this, jr_str(jls_f2a6c498fb90ee34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerEventHandler__s_getInstance_0%()
    LayerManagerEventHandler__clinit()
    Return LayerManagerEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function LayerManagerEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function LayerManagerEventHandler__new_0%()
    Local this%
    LayerManagerEventHandler__clinit()
    this = jnew(jcid_LayerManagerEventHandler, jsize_LayerManagerEventHandler)
    LayerManagerEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerManagerEventHandler__m_addListener_1__pO%(this%, p_layerManagerEventListener%)
    Local l_layerManagerEventListener%
    l_layerManagerEventListener = p_layerManagerEventListener
    If (jm_contains_1__hO__xLayerManagerEventListener(LayerManagerEventHandler__uget_list(this), l_layerManagerEventListener) = 0) Then
        jm_add_1__hO__xLayerManagerEventListener(LayerManagerEventHandler__uget_list(this), l_layerManagerEventListener)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(LayerManagerEventHandler__uget_list(this))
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
Function LayerManagerEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(LayerManagerEventHandler__uget_list(this), l_eventListenerInterface)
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
Function LayerManagerEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N68378%, l_layerManagerEventListener%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(LayerManagerEventHandler__uget_list(this))
    jfirst_N68378 = 1
    Repeat
        jfirst_N68378 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_layerManagerEventListener = jr_aget(jgetf_objectArray(LayerManagerEventHandler__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onCreateLayerManagerEvent_1__hO__xLayerManagerEvent(l_layerManagerEventListener, l_eventObject)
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
            jm_put_4__hSOSU(LayerManagerEventHandler__uget_logUtil(this), jgetf_EXCEPTION(LayerManagerEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function LayerManagerEventHandler__m_fireDeleteEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N68870%, l_layerManagerEventListener%, jt_0%, l_e%
    Local l_eventListenerInterfaceList%, l_eventListenerInterface%, l_layerManagerEventListenerInterface%
    Local l_listenerIndex%, jt_1%
    l_eventObject = p_eventObject
    l_index = jm_size_0(LayerManagerEventHandler__uget_list(this))
    jfirst_N68870 = 1
    Repeat
        jfirst_N68870 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_layerManagerEventListener = jr_aget(jgetf_objectArray(LayerManagerEventHandler__uget_list(this)), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onDeleteLayerManagerEvent_1__hO__xLayerManagerEvent(l_layerManagerEventListener, l_eventObject)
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
            jm_put_4__hSOSU(LayerManagerEventHandler__uget_logUtil(this), jgetf_EXCEPTION(LayerManagerEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
    l_eventListenerInterfaceList = LayerManagerEventHandler__uget_eventListenerInterfaceList(this)
    l_eventListenerInterface = 0
    l_layerManagerEventListenerInterface = 0
    l_listenerIndex = 0
    While (l_listenerIndex < jm_size_0(l_eventListenerInterfaceList))
        Repeat
            l_eventListenerInterface = jr_aget(jgetf_objectArray(l_eventListenerInterfaceList), l_listenerIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_layerManagerEventListenerInterface = (l_eventListenerInterface)
            jm_onDeleteLayerManagerEvent_1__hO__xLayerManagerEvent(l_layerManagerEventListenerInterface, l_eventObject)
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
            jm_put_4__hSOSU(LayerManagerEventHandler__uget_logUtil(this), jgetf_EXCEPTION(LayerManagerEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        l_listenerIndex = (l_listenerIndex + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_layerManagerEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_layerManagerEventListenerInterface = (l_eventListenerInterface)
    jm_onCreateLayerManagerEvent_1__hO__xLayerManagerEvent(l_layerManagerEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_686e697538050e46 "Create"
; jstr jls_f2a6c498fb90ee34 "Delete"

