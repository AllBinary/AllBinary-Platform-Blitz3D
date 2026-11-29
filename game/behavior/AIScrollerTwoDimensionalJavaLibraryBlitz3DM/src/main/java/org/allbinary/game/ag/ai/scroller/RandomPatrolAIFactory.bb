; jpackage org.allbinary.game.ag.ai.scroller
; jclass RandomPatrolAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global RandomPatrolAIFactory__sinit% = 0
Function RandomPatrolAIFactory__clinit%()
    If (RandomPatrolAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    RandomPatrolAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RandomPatrolAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RandomPatrolAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RandomPatrolAIFactory__initFields(this)
    Return 0
End Function
Function RandomPatrolAIFactory__new_0%()
    Local this%
    RandomPatrolAIFactory__clinit()
    this = jnew(jcid_RandomPatrolAIFactory, jsize_RandomPatrolAIFactory)
    RandomPatrolAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RandomPatrolAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return RandomPatrolAI__new_3(l_hashtable, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

