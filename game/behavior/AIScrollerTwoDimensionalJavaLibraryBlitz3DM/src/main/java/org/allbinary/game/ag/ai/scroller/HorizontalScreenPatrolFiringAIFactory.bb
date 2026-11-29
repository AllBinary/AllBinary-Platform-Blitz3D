; jpackage org.allbinary.game.ag.ai.scroller
; jclass HorizontalScreenPatrolFiringAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global HorizontalScreenPatrolFiringAIFactory__sinit% = 0
Function HorizontalScreenPatrolFiringAIFactory__clinit%()
    If (HorizontalScreenPatrolFiringAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolFiringAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HorizontalScreenPatrolFiringAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HorizontalScreenPatrolFiringAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HorizontalScreenPatrolFiringAIFactory__initFields(this)
    Return 0
End Function
Function HorizontalScreenPatrolFiringAIFactory__new_0%()
    Local this%
    HorizontalScreenPatrolFiringAIFactory__clinit()
    this = jnew(jcid_HorizontalScreenPatrolFiringAIFactory, jsize_HorizontalScreenPatrolFiringAIFactory)
    HorizontalScreenPatrolFiringAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HorizontalScreenPatrolFiringAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return HorizontalScreenPatrolAI__new_3(l_hashtable, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

