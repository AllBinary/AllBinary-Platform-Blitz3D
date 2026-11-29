; jpackage org.allbinary.game.ag.ai.tactical
; jclass HorizontalManeuverAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global HorizontalManeuverAIFactory__sinit% = 0
Function HorizontalManeuverAIFactory__clinit%()
    If (HorizontalManeuverAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    HorizontalManeuverAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HorizontalManeuverAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HorizontalManeuverAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HorizontalManeuverAIFactory__initFields(this)
    Return 0
End Function
Function HorizontalManeuverAIFactory__new_0%()
    Local this%
    HorizontalManeuverAIFactory__clinit()
    this = jnew(jcid_HorizontalManeuverAIFactory, jsize_HorizontalManeuverAIFactory)
    HorizontalManeuverAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HorizontalManeuverAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return HorizontalManeuverAI__new_2(l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

