; jpackage org.allbinary.game.ag.ai.scroller
; jclass RandomPatrolFlockingFiringAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global RandomPatrolFlockingFiringAIFactory__sinit% = 0
Function RandomPatrolFlockingFiringAIFactory__clinit%()
    If (RandomPatrolFlockingFiringAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    RandomPatrolFlockingFiringAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RandomPatrolFlockingFiringAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RandomPatrolFlockingFiringAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RandomPatrolFlockingFiringAIFactory__initFields(this)
    Return 0
End Function
Function RandomPatrolFlockingFiringAIFactory__new_0%()
    Local this%
    RandomPatrolFlockingFiringAIFactory__clinit()
    this = jnew(jcid_RandomPatrolFlockingFiringAIFactory, jsize_RandomPatrolFlockingFiringAIFactory)
    RandomPatrolFlockingFiringAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RandomPatrolFlockingFiringAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, l_artificialIntelligenceInterface%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_artificialIntelligenceInterface = jr_newArray(2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_artificialIntelligenceInterface, 0, RandomPatrolAI__new_3(l_hashtable, l_ownerLayerInterface, l_gameInput))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_artificialIntelligenceInterface, 1, TimedFireAI__new_3(1800, l_ownerLayerInterface, l_gameInput))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ArrayAI__new_3(l_artificialIntelligenceInterface, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

