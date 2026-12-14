; jpackage org.allbinary.media.graphics.geography.map.event
; jclass GeographicMapCellPositionEventHandler extends BasicEventHandler
; jfield GeographicMapCellPositionEventHandler list
Global GeographicMapCellPositionEventHandler__sinit% = 0
Global GeographicMapCellPositionEventHandler__sv_instance% = 0
Function GeographicMapCellPositionEventHandler__sget_instance%()
    GeographicMapCellPositionEventHandler__clinit()
    Return GeographicMapCellPositionEventHandler__sv_instance
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__sset_instance%(v%)
    GeographicMapCellPositionEventHandler__clinit()
    GeographicMapCellPositionEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__clinit%()
    If (GeographicMapCellPositionEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionEventHandler__sinit = 1
    BasicEventHandler__clinit()
    GeographicMapCellPositionEventHandler__sv_instance = GeographicMapCellPositionEventHandler__new_0()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__initFields%(this%)
    GeographicMapCellPositionEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__s_getInstance_0%()
    GeographicMapCellPositionEventHandler__clinit()
    Return GeographicMapCellPositionEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__new_0%()
    Local this%
    GeographicMapCellPositionEventHandler__clinit()
    this = jnew(jcid_GeographicMapCellPositionEventHandler, jsize_GeographicMapCellPositionEventHandler)
    GeographicMapCellPositionEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__m_addListener_1__pO%(this%, p_miniMapLayer%)
    Local l_miniMapLayer%
    l_miniMapLayer = p_miniMapLayer
    If (jm_contains_1__hO__xMiniMapLayer(GeographicMapCellPositionEventHandler__uget_list(this), l_miniMapLayer) = 0) Then
        jm_add_1__hO__xMiniMapLayer(GeographicMapCellPositionEventHandler__uget_list(this), l_miniMapLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(GeographicMapCellPositionEventHandler__uget_list(this))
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
Function GeographicMapCellPositionEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(GeographicMapCellPositionEventHandler__uget_list(this), l_eventListenerInterface)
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
Function GeographicMapCellPositionEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N70527%, l_miniMapLayer%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(GeographicMapCellPositionEventHandler__uget_list(this))
    jfirst_N70527 = 1
    Repeat
        jfirst_N70527 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_miniMapLayer = jm_get_1__hI(GeographicMapCellPositionEventHandler__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent(l_miniMapLayer, l_eventObject)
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
            jm_put_4__hSOSU(GeographicMapCellPositionEventHandler__uget_logUtil(this), jgetf_EXCEPTION(GeographicMapCellPositionEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function GeographicMapCellPositionEventHandler__m_fireRemoveEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_list%, l_index%, jfirst_N70966%, l_miniMapLayer%, jt_0%, l_e%, l_eventListenerInterface%
    Local l_geographicMapCellPositionEventListenerInterface%, l_size%, jfirst_N71374%, jt_1%
    l_eventObject = p_eventObject
    l_list = GeographicMapCellPositionEventHandler__uget_eventListenerInterfaceList(this)
    l_index = jm_size_0(GeographicMapCellPositionEventHandler__uget_list(this))
    jfirst_N70966 = 1
    Repeat
        jfirst_N70966 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_miniMapLayer = jm_get_1__hI(GeographicMapCellPositionEventHandler__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onRemoveGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent(l_miniMapLayer, l_eventObject)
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
            jm_put_4__hSOSU(GeographicMapCellPositionEventHandler__uget_logUtil(this), jgetf_EXCEPTION(GeographicMapCellPositionEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
    l_eventListenerInterface = 0
    l_geographicMapCellPositionEventListenerInterface = 0
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71374 = 1
    Repeat
        If (Not jfirst_N71374) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71374 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        Repeat
            l_eventListenerInterface = jm_get_1__hI(l_list, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_geographicMapCellPositionEventListenerInterface = (l_eventListenerInterface)
            jm_onRemoveGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent(l_geographicMapCellPositionEventListenerInterface, l_eventObject)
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
            jm_put_4__hSOSU(GeographicMapCellPositionEventHandler__uget_logUtil(this), jgetf_EXCEPTION(GeographicMapCellPositionEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_geographicMapCellPositionEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_geographicMapCellPositionEventListenerInterface = (l_eventListenerInterface)
    jm_onGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent(l_geographicMapCellPositionEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

