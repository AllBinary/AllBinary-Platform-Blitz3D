; jpackage org.allbinary.game.ag.ai
; jclass LurchRotationAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global LurchRotationAIFactory__sinit% = 0
Function LurchRotationAIFactory__clinit%()
    If (LurchRotationAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    LurchRotationAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LurchRotationAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LurchRotationAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LurchRotationAIFactory__initFields(this)
    Return 0
End Function
Function LurchRotationAIFactory__new_0%()
    Local this%
    LurchRotationAIFactory__clinit()
    this = jnew(jcid_LurchRotationAIFactory, jsize_LurchRotationAIFactory)
    LurchRotationAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LurchRotationAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return LurchRotationAI__new_2(l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

