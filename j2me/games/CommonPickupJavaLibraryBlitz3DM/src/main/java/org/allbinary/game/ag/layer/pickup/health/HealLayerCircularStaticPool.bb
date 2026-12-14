; jpackage org.allbinary.game.ag.layer.pickup.health
; jclass HealLayerCircularStaticPool extends AllBinaryLayerCircularPool
Global HealLayerCircularStaticPool__sinit% = 0
Function HealLayerCircularStaticPool__clinit%()
    If (HealLayerCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    HealLayerCircularStaticPool__sinit = 1
    AllBinaryLayerCircularPool__clinit()
    Return 0
    Return 0
End Function
Function HealLayerCircularStaticPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealLayerCircularStaticPool__init_2%(this%, p_allbinaryLayerFactoryInterface%, p_total%)
    Local l_allbinaryLayerFactoryInterface%, l_total%
    l_allbinaryLayerFactoryInterface = p_allbinaryLayerFactoryInterface
    l_total = p_total
    AllBinaryLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealLayerCircularStaticPool__initFields(this)
    AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__hOI__xAllBinaryLayerFactoryInterface_int(this, l_allbinaryLayerFactoryInterface, l_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealLayerCircularStaticPool__new_2%(p_allbinaryLayerFactoryInterface%, p_total%)
    Local this%
    HealLayerCircularStaticPool__clinit()
    this = jnew(jcid_HealLayerCircularStaticPool, jsize_HealLayerCircularStaticPool)
    HealLayerCircularStaticPool__init_2(this, p_allbinaryLayerFactoryInterface, p_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealLayerCircularStaticPool__m_visit_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%, l_healLayer%, l_healthInterfaceCompositeInterface%, l_healthInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    l_healLayer = jm_getNextInstance_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_healthInterfaceCompositeInterface = l_sourceLayerInterface
    l_healthInterface = jm_getHealthInterface_0(l_healthInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO__xHealthInterface(l_healLayer, l_healthInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

