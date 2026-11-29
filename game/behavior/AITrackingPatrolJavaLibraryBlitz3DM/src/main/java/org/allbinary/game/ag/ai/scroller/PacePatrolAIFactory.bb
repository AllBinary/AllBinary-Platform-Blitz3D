; jpackage org.allbinary.game.ag.ai.scroller
; jclass PacePatrolAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global PacePatrolAIFactory__sinit% = 0
Function PacePatrolAIFactory__clinit%()
    If (PacePatrolAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    PacePatrolAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PacePatrolAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PacePatrolAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PacePatrolAIFactory__initFields(this)
    Return 0
End Function
Function PacePatrolAIFactory__new_0%()
    Local this%
    PacePatrolAIFactory__clinit()
    this = jnew(jcid_PacePatrolAIFactory, jsize_PacePatrolAIFactory)
    PacePatrolAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PacePatrolAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    jm_put_2__hUU(l_hashtable, BasePatrolAI__sget_MAX_DISTANCE(), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 220))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PacePatrolAI__new_3(l_hashtable, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

