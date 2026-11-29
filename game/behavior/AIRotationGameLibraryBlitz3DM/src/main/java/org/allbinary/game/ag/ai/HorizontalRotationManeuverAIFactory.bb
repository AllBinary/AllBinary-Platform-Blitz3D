; jpackage org.allbinary.game.ag.ai
; jclass HorizontalRotationManeuverAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global HorizontalRotationManeuverAIFactory__sinit% = 0
Function HorizontalRotationManeuverAIFactory__clinit%()
    If (HorizontalRotationManeuverAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    HorizontalRotationManeuverAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HorizontalRotationManeuverAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HorizontalRotationManeuverAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HorizontalRotationManeuverAIFactory__initFields(this)
    Return 0
End Function
Function HorizontalRotationManeuverAIFactory__new_0%()
    Local this%
    HorizontalRotationManeuverAIFactory__clinit()
    this = jnew(jcid_HorizontalRotationManeuverAIFactory, jsize_HorizontalRotationManeuverAIFactory)
    HorizontalRotationManeuverAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HorizontalRotationManeuverAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return HorizontaRotationManeuverAI__new_2(l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

