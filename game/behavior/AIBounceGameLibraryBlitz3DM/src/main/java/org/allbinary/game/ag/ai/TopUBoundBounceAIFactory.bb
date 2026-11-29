; jpackage org.allbinary.game.ag.ai
; jclass TopUBoundBounceAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global TopUBoundBounceAIFactory__sinit% = 0
Function TopUBoundBounceAIFactory__clinit%()
    If (TopUBoundBounceAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    TopUBoundBounceAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TopUBoundBounceAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TopUBoundBounceAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TopUBoundBounceAIFactory__initFields(this)
    Return 0
End Function
Function TopUBoundBounceAIFactory__new_0%()
    Local this%
    TopUBoundBounceAIFactory__clinit()
    this = jnew(jcid_TopUBoundBounceAIFactory, jsize_TopUBoundBounceAIFactory)
    TopUBoundBounceAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TopUBoundBounceAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, l_velocityInterfaceCompositeInterface%
    Local l_velocityInterface%, l_maxDistancePerTick%, l_halfWidth%, l_halfHeight%, l_point%
    Local l_displayInfo%, l_rectangle%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_velocityInterfaceCompositeInterface = l_ownerLayerInterface
    l_velocityInterface = jm_getVelocityProperties_0(l_velocityInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_maxDistancePerTick = (jishr(jm_getMaxForwardVelocity_0(l_velocityInterface), jm_getScaledFactor_0(jm_getVelocityXBasicDecimalP_0(l_velocityInterface))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = (((jm_getWidth_0(l_ownerLayerInterface) * 2) + l_maxDistancePerTick) + 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfHeight = (((jm_getHeight_0(l_ownerLayerInterface) * 2) + l_maxDistancePerTick) + 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = jm_createXY_2__hII(PointFactory__s_getInstance_0(), l_halfWidth, (l_halfHeight + 60))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle = Rectangle__new_3(l_point, (((jm_getLastWidth_0(l_displayInfo) - l_halfWidth) - jm_getX_0(l_point))), (((jm_getLastHeight_0(l_displayInfo) - l_halfHeight) - jm_getY_0(l_point))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BoundBounceAI__new_4(l_ownerLayerInterface, l_gameInput, TopULayerBounds__new_1(l_rectangle), ReverseVelocityBoundsVisitor__new_1(l_ownerLayerInterface))
    Return 0
    Return 0
End Function

