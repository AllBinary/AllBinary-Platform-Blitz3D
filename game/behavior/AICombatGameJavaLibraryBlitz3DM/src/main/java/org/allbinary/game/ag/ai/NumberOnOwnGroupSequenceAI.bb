; jpackage org.allbinary.game.ag.ai
; jclass NumberOnOwnGroupSequenceAI extends SequenceAI
; jfield NumberOnOwnGroupSequenceAI numberOnSameTeam
Global NumberOnOwnGroupSequenceAI__sinit% = 0
Function NumberOnOwnGroupSequenceAI__clinit%()
    If (NumberOnOwnGroupSequenceAI__sinit <> 0) Then
        Return 0
    EndIf
    NumberOnOwnGroupSequenceAI__sinit = 1
    SequenceAI__clinit()
    Return 0
    Return 0
End Function
Function NumberOnOwnGroupSequenceAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function NumberOnOwnGroupSequenceAI__init_4%(this%, p_numberOnSameTeam%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local l_numberOnSameTeam%, l_artificialIntelligenceInterface%, l_ownerLayerInterface%, l_gameInput%
    l_numberOnSameTeam = p_numberOnSameTeam
    l_artificialIntelligenceInterface = p_artificialIntelligenceInterface
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    SequenceAI__init_3(this, l_artificialIntelligenceInterface, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberOnOwnGroupSequenceAI__initFields(this)
    NumberOnOwnGroupSequenceAI__uset_numberOnSameTeam(this, l_numberOnSameTeam)
    Return 0
    Return 0
End Function
Function NumberOnOwnGroupSequenceAI__new_4%(p_numberOnSameTeam%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    NumberOnOwnGroupSequenceAI__clinit()
    this = jnew(jcid_NumberOnOwnGroupSequenceAI, jsize_NumberOnOwnGroupSequenceAI)
    NumberOnOwnGroupSequenceAI__init_4(this, p_numberOnSameTeam, p_artificialIntelligenceInterface, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NumberOnOwnGroupSequenceAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_index%, l_size%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_getIndex_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_alen(NumberOnOwnGroupSequenceAI__uget_numberOnSameTeam(this)) > l_index) Then
        l_size = jm_getGroupSizeFromInterface_1__hO__xAllBinaryLayer(GroupLayerManagerListener__s_getInstance_0(), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_intValue_0(jr_aget(NumberOnOwnGroupSequenceAI__uget_numberOnSameTeam(this), l_index)) > l_size) Then
            jm_next_0(this)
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

