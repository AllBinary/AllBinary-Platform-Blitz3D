; jpackage org.allbinary.game.combat.destroy.event
; jclass DestroyEventCircularStaticPool extends Object
; jfield DestroyEventCircularStaticPool EVENT_POOL
Global DestroyEventCircularStaticPool__sinit% = 0
Global DestroyEventCircularStaticPool__sv_instance% = 0
Function DestroyEventCircularStaticPool__sget_instance%()
    DestroyEventCircularStaticPool__clinit()
    Return DestroyEventCircularStaticPool__sv_instance
    Return 0
End Function
Function DestroyEventCircularStaticPool__sset_instance%(v%)
    DestroyEventCircularStaticPool__clinit()
    DestroyEventCircularStaticPool__sv_instance = v
    Return v
    Return 0
End Function
Function DestroyEventCircularStaticPool__clinit%()
    If (DestroyEventCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    DestroyEventCircularStaticPool__sinit = 1
    Object__clinit()
    DestroyEventCircularStaticPool__sv_instance = DestroyEventCircularStaticPool__new_0()
    Return 0
    Return 0
End Function
Function DestroyEventCircularStaticPool__initFields%(this%)
    DestroyEventCircularStaticPool__uset_EVENT_POOL(this, AllBinaryEventCircularPool__new_1(20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyEventCircularStaticPool__s_getInstance_0%()
    DestroyEventCircularStaticPool__clinit()
    Return DestroyEventCircularStaticPool__sget_instance()
    Return 0
    Return 0
End Function
Function DestroyEventCircularStaticPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DestroyEventCircularStaticPool__initFields(this)
    Return 0
    Return 0
End Function
Function DestroyEventCircularStaticPool__new_0%()
    Local this%
    DestroyEventCircularStaticPool__clinit()
    this = jnew(jcid_DestroyEventCircularStaticPool, jsize_DestroyEventCircularStaticPool)
    DestroyEventCircularStaticPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DestroyEventCircularStaticPool__m_init_1__pO%(this%, p_combatGameCanvas%)
    Local l_combatGameCanvas%
    l_combatGameCanvas = p_combatGameCanvas
    jm_initAllBinaryEventCircularPool_1__hO__xDestroyEventFactory(DestroyEventCircularStaticPool__uget_EVENT_POOL(this), DestroyEventFactory__new_1(l_combatGameCanvas))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyEventCircularStaticPool__m_getInstanceForLayer_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_destroyedEvent%
    l_layerInterface = p_layerInterface
    l_destroyedEvent = jm_getNextInstance_0(DestroyEventCircularStaticPool__uget_EVENT_POOL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerInterfaceForCircularStaticPool_1__hO__xAllBinaryLayer(l_destroyedEvent, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_destroyedEvent
    Return 0
    Return 0
End Function

