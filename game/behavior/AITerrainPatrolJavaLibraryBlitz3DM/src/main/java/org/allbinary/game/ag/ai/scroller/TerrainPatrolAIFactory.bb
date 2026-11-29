; jpackage org.allbinary.game.ag.ai.scroller
; jclass TerrainPatrolAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global TerrainPatrolAIFactory__sinit% = 0
Function TerrainPatrolAIFactory__clinit%()
    If (TerrainPatrolAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    TerrainPatrolAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TerrainPatrolAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TerrainPatrolAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TerrainPatrolAIFactory__initFields(this)
    Return 0
End Function
Function TerrainPatrolAIFactory__new_0%()
    Local this%
    TerrainPatrolAIFactory__clinit()
    this = jnew(jcid_TerrainPatrolAIFactory, jsize_TerrainPatrolAIFactory)
    TerrainPatrolAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TerrainPatrolAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    jm_put_2__hUU(l_hashtable, BasePatrolAI__sget_MAX_DISTANCE(), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 220))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TerrainPatrolAI__new_3(l_hashtable, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

