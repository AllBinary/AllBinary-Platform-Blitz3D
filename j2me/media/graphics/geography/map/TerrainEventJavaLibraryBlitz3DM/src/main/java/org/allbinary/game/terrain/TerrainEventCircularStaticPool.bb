; jpackage org.allbinary.game.terrain
; jclass TerrainEventCircularStaticPool extends Object
; jfield TerrainEventCircularStaticPool EVENT_POOL
Global TerrainEventCircularStaticPool__sinit% = 0
Global TerrainEventCircularStaticPool__sv_instance% = 0
Function TerrainEventCircularStaticPool__sget_instance%()
    TerrainEventCircularStaticPool__clinit()
    Return TerrainEventCircularStaticPool__sv_instance
    Return 0
End Function
Function TerrainEventCircularStaticPool__sset_instance%(v%)
    TerrainEventCircularStaticPool__clinit()
    TerrainEventCircularStaticPool__sv_instance = v
    Return v
    Return 0
End Function
Function TerrainEventCircularStaticPool__clinit%()
    If (TerrainEventCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    TerrainEventCircularStaticPool__sinit = 1
    Object__clinit()
    TerrainEventCircularStaticPool__sv_instance = TerrainEventCircularStaticPool__new_0()
    Return 0
    Return 0
End Function
Function TerrainEventCircularStaticPool__initFields%(this%)
    TerrainEventCircularStaticPool__uset_EVENT_POOL(this, AllBinaryEventCircularPool__new_1(20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventCircularStaticPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TerrainEventCircularStaticPool__initFields(this)
    Return 0
End Function
Function TerrainEventCircularStaticPool__new_0%()
    Local this%
    TerrainEventCircularStaticPool__clinit()
    this = jnew(jcid_TerrainEventCircularStaticPool, jsize_TerrainEventCircularStaticPool)
    TerrainEventCircularStaticPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TerrainEventCircularStaticPool__s_getInstance_0%()
    TerrainEventCircularStaticPool__clinit()
    Return TerrainEventCircularStaticPool__sget_instance()
    Return 0
    Return 0
End Function
Function TerrainEventCircularStaticPool__m_init_0%(this%)
    jm_initAllBinaryEventCircularPool_1__hO__xTerrainEventFactory(TerrainEventCircularStaticPool__uget_EVENT_POOL(this), TerrainEventFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEventCircularStaticPool__m_getNext_1__pO%(this%, p_basicTerrainInfo%)
    Local l_basicTerrainInfo%, l_trackingEvent%
    l_basicTerrainInfo = p_basicTerrainInfo
    l_trackingEvent = jm_getNextInstance_0(TerrainEventCircularStaticPool__uget_EVENT_POOL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicTerrainInfoForCircularStaticPool_1__hO__xBasicTerrainInfo(l_trackingEvent, l_basicTerrainInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_trackingEvent
    Return 0
    Return 0
End Function

