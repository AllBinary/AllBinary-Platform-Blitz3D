; jpackage org.allbinary.game.tracking
; jclass TrackingEventCircularStaticPool extends Object
; jfield TrackingEventCircularStaticPool EVENT_POOL
Global TrackingEventCircularStaticPool__sinit% = 0
Global TrackingEventCircularStaticPool__sv_instance% = 0
Function TrackingEventCircularStaticPool__sget_instance%()
    TrackingEventCircularStaticPool__clinit()
    Return TrackingEventCircularStaticPool__sv_instance
    Return 0
End Function
Function TrackingEventCircularStaticPool__sset_instance%(v%)
    TrackingEventCircularStaticPool__clinit()
    TrackingEventCircularStaticPool__sv_instance = v
    Return v
    Return 0
End Function
Function TrackingEventCircularStaticPool__clinit%()
    If (TrackingEventCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    TrackingEventCircularStaticPool__sinit = 1
    Object__clinit()
    TrackingEventCircularStaticPool__sv_instance = TrackingEventCircularStaticPool__new_0()
    Return 0
    Return 0
End Function
Function TrackingEventCircularStaticPool__initFields%(this%)
    TrackingEventCircularStaticPool__uset_EVENT_POOL(this, AllBinaryEventCircularPool__new_1(20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrackingEventCircularStaticPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TrackingEventCircularStaticPool__initFields(this)
    Return 0
End Function
Function TrackingEventCircularStaticPool__new_0%()
    Local this%
    TrackingEventCircularStaticPool__clinit()
    this = jnew(jcid_TrackingEventCircularStaticPool, jsize_TrackingEventCircularStaticPool)
    TrackingEventCircularStaticPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrackingEventCircularStaticPool__s_getInstance_0%()
    TrackingEventCircularStaticPool__clinit()
    Return TrackingEventCircularStaticPool__sget_instance()
    Return 0
    Return 0
End Function
Function TrackingEventCircularStaticPool__m_init_0%(this%)
    jm_initAllBinaryEventCircularPool_1__hO__xTrackingEventFactory(TrackingEventCircularStaticPool__uget_EVENT_POOL(this), TrackingEventFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrackingEventCircularStaticPool__m_getNextInstance_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_trackingEvent%
    l_layerInterface = p_layerInterface
    l_trackingEvent = jm_getNextInstance_0(TrackingEventCircularStaticPool__uget_EVENT_POOL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerInterfaceForCircularStaticPool_1__hO__xAllBinaryLayer(l_trackingEvent, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_trackingEvent
    Return 0
    Return 0
End Function

