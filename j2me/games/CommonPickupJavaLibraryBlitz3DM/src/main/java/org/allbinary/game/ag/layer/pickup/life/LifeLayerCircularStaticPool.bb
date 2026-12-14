; jpackage org.allbinary.game.ag.layer.pickup.life
; jclass LifeLayerCircularStaticPool extends AllBinaryLayerCircularPool
Global LifeLayerCircularStaticPool__sinit% = 0
Function LifeLayerCircularStaticPool__clinit%()
    If (LifeLayerCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    LifeLayerCircularStaticPool__sinit = 1
    AllBinaryLayerCircularPool__clinit()
    Return 0
    Return 0
End Function
Function LifeLayerCircularStaticPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function LifeLayerCircularStaticPool__init_2%(this%, p_allbinaryLayerFactoryInterface%, p_total%)
    Local l_allbinaryLayerFactoryInterface%, l_total%
    l_allbinaryLayerFactoryInterface = p_allbinaryLayerFactoryInterface
    l_total = p_total
    AllBinaryLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LifeLayerCircularStaticPool__initFields(this)
    AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__hOI__xAllBinaryLayerFactoryInterface_int(this, l_allbinaryLayerFactoryInterface, l_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LifeLayerCircularStaticPool__new_2%(p_allbinaryLayerFactoryInterface%, p_total%)
    Local this%
    LifeLayerCircularStaticPool__clinit()
    this = jnew(jcid_LifeLayerCircularStaticPool, jsize_LifeLayerCircularStaticPool)
    LifeLayerCircularStaticPool__init_2(this, p_allbinaryLayerFactoryInterface, p_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LifeLayerCircularStaticPool__m_visit_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%, l_lifeLayer%, l_lifeInterfaceCompositeInterface%, l_lifeInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    l_lifeLayer = jm_getNextInstance_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_lifeInterfaceCompositeInterface = l_sourceLayerInterface
    l_lifeInterface = jm_getLifeInterface_0(l_lifeInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO__xLife(l_lifeLayer, l_lifeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

