; jpackage org.allbinary.game.ag.layer.pickup.points
; jclass PointsLayerCircularStaticPool extends AllBinaryLayerCircularPool
Global PointsLayerCircularStaticPool__sinit% = 0
Function PointsLayerCircularStaticPool__clinit%()
    If (PointsLayerCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    PointsLayerCircularStaticPool__sinit = 1
    AllBinaryLayerCircularPool__clinit()
    Return 0
    Return 0
End Function
Function PointsLayerCircularStaticPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function PointsLayerCircularStaticPool__init_2%(this%, p_allbinaryLayerFactoryInterface%, p_total%)
    Local l_allbinaryLayerFactoryInterface%, l_total%
    l_allbinaryLayerFactoryInterface = p_allbinaryLayerFactoryInterface
    l_total = p_total
    AllBinaryLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsLayerCircularStaticPool__initFields(this)
    AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__hOI__xAllBinaryLayerFactoryInterface_int(this, l_allbinaryLayerFactoryInterface, l_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PointsLayerCircularStaticPool__new_2%(p_allbinaryLayerFactoryInterface%, p_total%)
    Local this%
    PointsLayerCircularStaticPool__clinit()
    this = jnew(jcid_PointsLayerCircularStaticPool, jsize_PointsLayerCircularStaticPool)
    PointsLayerCircularStaticPool__init_2(this, p_allbinaryLayerFactoryInterface, p_total)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointsLayerCircularStaticPool__m_visit_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%, l_pointsLayer%, l_scoreableInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    l_pointsLayer = jm_getNextInstance_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scoreableInterface = l_sourceLayerInterface
    jm_visit_1__hO__xScoreableInterface(l_pointsLayer, l_scoreableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

