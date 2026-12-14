; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapEventHandler extends BasicEventHandler
; jfield GeographicMapEventHandler list
Global GeographicMapEventHandler__sinit% = 0
Global GeographicMapEventHandler__sv_instance% = 0
Function GeographicMapEventHandler__sget_instance%()
    GeographicMapEventHandler__clinit()
    Return GeographicMapEventHandler__sv_instance
    Return 0
End Function
Function GeographicMapEventHandler__sset_instance%(v%)
    GeographicMapEventHandler__clinit()
    GeographicMapEventHandler__sv_instance = v
    Return v
    Return 0
End Function
Function GeographicMapEventHandler__clinit%()
    If (GeographicMapEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapEventHandler__sinit = 1
    BasicEventHandler__clinit()
    GeographicMapEventHandler__sv_instance = GeographicMapEventHandler__new_0()
    Return 0
    Return 0
End Function
Function GeographicMapEventHandler__initFields%(this%)
    GeographicMapEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapEventHandler__s_getInstance_0%()
    GeographicMapEventHandler__clinit()
    Return GeographicMapEventHandler__sget_instance()
    Return 0
    Return 0
End Function
Function GeographicMapEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function GeographicMapEventHandler__new_0%()
    Local this%
    GeographicMapEventHandler__clinit()
    this = jnew(jcid_GeographicMapEventHandler, jsize_GeographicMapEventHandler)
    GeographicMapEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapEventHandler__m_addListener_1__pO%(this%, p_gameLayer%)
    Local l_gameLayer%
    l_gameLayer = p_gameLayer
    If (jm_contains_1__hO__xAllBinaryGameLayer(GeographicMapEventHandler__uget_list(this), l_gameLayer) = 0) Then
        jm_add_1__hO__xAllBinaryGameLayer(GeographicMapEventHandler__uget_list(this), l_gameLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(GeographicMapEventHandler__uget_list(this))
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
Function GeographicMapEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(GeographicMapEventHandler__uget_list(this), l_eventListenerInterface)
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
Function GeographicMapEventHandler__m_fireEvent_0%(this%)
    Local l_index%, jfirst_N69976%, l_gameLayer%, jt_0%, l_e%
    l_index = jm_size_0(GeographicMapEventHandler__uget_list(this))
    jfirst_N69976 = 1
    Repeat
        jfirst_N69976 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_gameLayer = jm_get_1__hI(GeographicMapEventHandler__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_move_0(l_gameLayer)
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
            jm_put_4__hSOSU(GeographicMapEventHandler__uget_logUtil(this), jgetf_EXCEPTION(GeographicMapEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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

