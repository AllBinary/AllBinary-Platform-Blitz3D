; jpackage org.allbinary.game.terrain
; jclass TerrainEventHandler extends BasicEventHandler
; jfield TerrainEventHandler list
Global TerrainEventHandler__sinit% = 0
Global TerrainEventHandler__sv_hashtable% = 0
Function TerrainEventHandler__sget_hashtable%()
    TerrainEventHandler__clinit()
    Return TerrainEventHandler__sv_hashtable
    Return 0
End Function
Function TerrainEventHandler__sset_hashtable%(v%)
    TerrainEventHandler__clinit()
    TerrainEventHandler__sv_hashtable = v
    Return v
    Return 0
End Function
Function TerrainEventHandler__clinit%()
    If (TerrainEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    TerrainEventHandler__sinit = 1
    BasicEventHandler__clinit()
    TerrainEventHandler__sv_hashtable = jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function TerrainEventHandler__initFields%(this%)
    TerrainEventHandler__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventHandler__s_init_0%()
    TerrainEventHandler__clinit()
    TerrainEventHandler__sset_hashtable(jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventHandler__s_getInstance_1__pO%(p_anyType%)
    Local l_anyType%, l_eventHandlerCanBeNull%
    TerrainEventHandler__clinit()
    l_anyType = p_anyType
    l_eventHandlerCanBeNull = jm_get_1__hO__xAny(TerrainEventHandler__sget_hashtable(), l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_eventHandlerCanBeNull = 0) Then
        l_eventHandlerCanBeNull = TerrainEventHandler__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hOO__xAny_Any(TerrainEventHandler__sget_hashtable(), l_anyType, l_eventHandlerCanBeNull)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_eventHandlerCanBeNull
    Return 0
    Return 0
End Function
Function TerrainEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TerrainEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function TerrainEventHandler__new_0%()
    Local this%
    TerrainEventHandler__clinit()
    this = jnew(jcid_TerrainEventHandler, jsize_TerrainEventHandler)
    TerrainEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TerrainEventHandler__m_addListener_1__pO%(this%, p_terrainEventListener%)
    Local l_terrainEventListener%
    l_terrainEventListener = p_terrainEventListener
    If (jm_contains_1__hO__xTerrainEventListener(TerrainEventHandler__uget_list(this), l_terrainEventListener) = 0) Then
        jm_add_1__hO__xTerrainEventListener(TerrainEventHandler__uget_list(this), l_terrainEventListener)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventHandler__m_removeAllListeners_0%(this%)
    jm_clear_0(TerrainEventHandler__uget_list(this))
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
Function TerrainEventHandler__m_removeListener_1__pO%(this%, p_eventListenerInterface%)
    Local l_eventListenerInterface%
    l_eventListenerInterface = p_eventListenerInterface
    jm_remove_1__hO__xEventListenerInterface(TerrainEventHandler__uget_list(this), l_eventListenerInterface)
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
Function TerrainEventHandler__m_fireEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_index%, jfirst_N69463%, l_terrainEventListener%, jt_0%, l_e%
    l_eventObject = p_eventObject
    l_index = jm_size_0(TerrainEventHandler__uget_list(this))
    jfirst_N69463 = 1
    Repeat
        jfirst_N69463 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        Repeat
            l_terrainEventListener = jm_get_1__hI(TerrainEventHandler__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onTerrainEvent_1__hO__xTerrainEvent(l_terrainEventListener, l_eventObject)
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
            jm_put_4__hSOSU(TerrainEventHandler__uget_logUtil(this), jgetf_EXCEPTION(TerrainEventHandler__uget_commonStrings(this)), this, jgetf_FIRE_EVENT(EventStrings__s_getInstance_0()), l_e)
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
Function TerrainEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_terrainEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_terrainEventListenerInterface = l_eventListenerInterface
    jm_onTerrainEvent_1__hO__xTerrainEvent(l_terrainEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

