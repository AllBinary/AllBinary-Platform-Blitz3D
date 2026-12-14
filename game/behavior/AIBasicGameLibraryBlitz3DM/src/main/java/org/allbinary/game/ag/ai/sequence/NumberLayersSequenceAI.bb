; jpackage org.allbinary.game.ag.ai.sequence
; jclass NumberLayersSequenceAI extends SequenceAI
; jfield NumberLayersSequenceAI numberOfLayersLeft
Global NumberLayersSequenceAI__sinit% = 0
Function NumberLayersSequenceAI__clinit%()
    If (NumberLayersSequenceAI__sinit <> 0) Then
        Return 0
    EndIf
    NumberLayersSequenceAI__sinit = 1
    SequenceAI__clinit()
    Return 0
    Return 0
End Function
Function NumberLayersSequenceAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function NumberLayersSequenceAI__init_4%(this%, p_numberOfEnemiesLeft%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local l_numberOfEnemiesLeft%, l_artificialIntelligenceInterface%, l_ownerLayerInterface%
    Local l_gameInput%
    l_numberOfEnemiesLeft = p_numberOfEnemiesLeft
    l_artificialIntelligenceInterface = p_artificialIntelligenceInterface
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    SequenceAI__init_3(this, l_artificialIntelligenceInterface, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberLayersSequenceAI__initFields(this)
    NumberLayersSequenceAI__uset_numberOfLayersLeft(this, l_numberOfEnemiesLeft)
    Return 0
    Return 0
End Function
Function NumberLayersSequenceAI__new_4%(p_numberOfEnemiesLeft%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    NumberLayersSequenceAI__clinit()
    this = jnew(jcid_NumberLayersSequenceAI, jsize_NumberLayersSequenceAI)
    NumberLayersSequenceAI__init_4(this, p_numberOfEnemiesLeft, p_artificialIntelligenceInterface, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NumberLayersSequenceAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_getIndex_0(this) = 0) Then
        If (jm_getSize_0(l_allBinaryLayerManager) < NumberLayersSequenceAI__uget_numberOfLayersLeft(this)) Then
            jm_setIndex_1__hI(this, 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    SequenceAI__m_processAI_1__hO__xAllBinaryLayerManager(this, l_allBinaryLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

