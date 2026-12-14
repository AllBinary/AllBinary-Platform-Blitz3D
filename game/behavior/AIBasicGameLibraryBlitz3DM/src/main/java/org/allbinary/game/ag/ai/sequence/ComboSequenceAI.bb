; jpackage org.allbinary.game.ag.ai.sequence
; jclass ComboSequenceAI extends SequenceAI
Global ComboSequenceAI__sinit% = 0
Function ComboSequenceAI__clinit%()
    If (ComboSequenceAI__sinit <> 0) Then
        Return 0
    EndIf
    ComboSequenceAI__sinit = 1
    SequenceAI__clinit()
    Return 0
    Return 0
End Function
Function ComboSequenceAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function ComboSequenceAI__init_3%(this%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local l_artificialIntelligenceInterface%, l_ownerLayerInterface%, l_gameInput%
    l_artificialIntelligenceInterface = p_artificialIntelligenceInterface
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    SequenceAI__init_3(this, l_artificialIntelligenceInterface, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComboSequenceAI__initFields(this)
    Return 0
    Return 0
End Function
Function ComboSequenceAI__new_3%(p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    ComboSequenceAI__clinit()
    this = jnew(jcid_ComboSequenceAI, jsize_ComboSequenceAI)
    ComboSequenceAI__init_3(this, p_artificialIntelligenceInterface, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ComboSequenceAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_artificialIntelligenceInterfaceArray%, l_size%, l_index%
    Local jfirst_N70259%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_artificialIntelligenceInterfaceArray = jm_getArtificialIntelligenceInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_artificialIntelligenceInterfaceArray)
    l_index = 0
    jfirst_N70259 = 1
    Repeat
        If (Not jfirst_N70259) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70259 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_setIndex_1__hI(this, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        SequenceAI__m_processAI_1__hO__xAllBinaryLayerManager(this, l_allBinaryLayerManager)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

