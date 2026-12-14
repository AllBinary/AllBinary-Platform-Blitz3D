; jpackage org.allbinary.game.terrain
; jclass TerrainEventListener extends Object implements TerrainEventListenerInterface
; jfield TerrainEventListener list
Global TerrainEventListener__sinit% = 0
Function TerrainEventListener__clinit%()
    If (TerrainEventListener__sinit <> 0) Then
        Return 0
    EndIf
    TerrainEventListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TerrainEventListener__initFields%(this%)
    TerrainEventListener__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TerrainEventListener__initFields(this)
    Return 0
End Function
Function TerrainEventListener__new_0%()
    Local this%
    TerrainEventListener__clinit()
    this = jnew(jcid_TerrainEventListener, jsize_TerrainEventListener)
    TerrainEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TerrainEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventListener__m_onTerrainEvent_1__pO%(this%, p_terrainEvent%)
    Local l_terrainEvent%
    l_terrainEvent = p_terrainEvent
    jm_clear_0(TerrainEventListener__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xTerrainEvent(TerrainEventListener__uget_list(this), l_terrainEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventListener__m_getList_0%(this%)
    Return TerrainEventListener__uget_list(this)
    Return 0
    Return 0
End Function

