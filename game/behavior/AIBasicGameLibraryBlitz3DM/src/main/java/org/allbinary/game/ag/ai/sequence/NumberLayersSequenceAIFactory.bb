; jpackage org.allbinary.game.ag.ai.sequence
; jclass NumberLayersSequenceAIFactory extends Object
Global NumberLayersSequenceAIFactory__sinit% = 0
Function NumberLayersSequenceAIFactory__clinit%()
    If (NumberLayersSequenceAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    NumberLayersSequenceAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NumberLayersSequenceAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NumberLayersSequenceAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NumberLayersSequenceAIFactory__initFields(this)
    Return 0
End Function
Function NumberLayersSequenceAIFactory__new_0%()
    Local this%
    NumberLayersSequenceAIFactory__clinit()
    this = jnew(jcid_NumberLayersSequenceAIFactory, jsize_NumberLayersSequenceAIFactory)
    NumberLayersSequenceAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NumberLayersSequenceAIFactory__m_getInstance_4__pIAOO%(this%, p_numberOfEnemiesLeft%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local l_numberOfEnemiesLeft%, l_artificialIntelligenceInterface%, l_ownerLayerInterface%
    Local l_gameInput%
    l_numberOfEnemiesLeft = p_numberOfEnemiesLeft
    l_artificialIntelligenceInterface = p_artificialIntelligenceInterface
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return NumberLayersSequenceAI__new_4(l_numberOfEnemiesLeft, l_artificialIntelligenceInterface, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

