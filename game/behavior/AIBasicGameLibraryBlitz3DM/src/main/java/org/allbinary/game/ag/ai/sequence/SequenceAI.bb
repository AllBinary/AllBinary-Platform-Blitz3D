; jpackage org.allbinary.game.ag.ai.sequence
; jclass SequenceAI extends ArrayAI
; jfield SequenceAI index
Global SequenceAI__sinit% = 0
Global SequenceAI__sv_SEQUENCE_AI% = 0
Function SequenceAI__sget_SEQUENCE_AI%()
    SequenceAI__clinit()
    Return SequenceAI__sv_SEQUENCE_AI
    Return 0
End Function
Function SequenceAI__sset_SEQUENCE_AI%(v%)
    SequenceAI__clinit()
    SequenceAI__sv_SEQUENCE_AI = v
    Return v
    Return 0
End Function
Function SequenceAI__clinit%()
    If (SequenceAI__sinit <> 0) Then
        Return 0
    EndIf
    SequenceAI__sinit = 1
    ArrayAI__clinit()
    SequenceAI__sv_SEQUENCE_AI = jr_str(jls_8bf696391916df1a)
    Return 0
    Return 0
End Function
Function SequenceAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function SequenceAI__init_3%(this%, p_artificialIntelligenceInterfaceArray%, p_ownerLayerInterface%, p_gameInput%)
    Local l_artificialIntelligenceInterfaceArray%, l_ownerLayerInterface%, l_gameInput%
    l_artificialIntelligenceInterfaceArray = p_artificialIntelligenceInterfaceArray
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    ArrayAI__init_3(this, l_artificialIntelligenceInterfaceArray, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SequenceAI__initFields(this)
    Return 0
    Return 0
End Function
Function SequenceAI__new_3%(p_artificialIntelligenceInterfaceArray%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    SequenceAI__clinit()
    this = jnew(jcid_SequenceAI, jsize_SequenceAI)
    SequenceAI__init_3(this, p_artificialIntelligenceInterfaceArray, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SequenceAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jm_processAI_1__hO__xAllBinaryLayerManager(jr_aget(jm_getArtificialIntelligenceInterface_0(this), SequenceAI__uget_index(this)), l_allBinaryLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SequenceAI__m_next_0%(this%)
    Local l_artificialIntelligenceInterface%, l_artificialIntelligenceTransitionInterface%
    SequenceAI__uset_index(this, (SequenceAI__uget_index(this) + 1))
    l_artificialIntelligenceInterface = jm_getSelectedArtificialIntelligenceInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getId_0(l_artificialIntelligenceInterface) = ArtificialIntelligence__sget_AI_ID()) Then
        l_artificialIntelligenceTransitionInterface = l_artificialIntelligenceInterface
        jm_transition_0(l_artificialIntelligenceTransitionInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SequenceAI__m_getIndex_0%(this%)
    Return SequenceAI__uget_index(this)
    Return 0
    Return 0
End Function
Function SequenceAI__m_setIndex_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    SequenceAI__uset_index(this, l_index)
    Return 0
    Return 0
End Function
Function SequenceAI__m_getSelectedArtificialIntelligenceInterface_0%(this%)
    Return jr_aget(jm_getArtificialIntelligenceInterface_0(this), SequenceAI__uget_index(this))
    Return 0
    Return 0
End Function
Function SequenceAI__m_getName_0%(this%)
    Return SequenceAI__sget_SEQUENCE_AI()
    Return 0
    Return 0
End Function
Function SequenceAI__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ArrayAI__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cea2c35ee5baf9e1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getSelectedArtificialIntelligenceInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_8bf696391916df1a "Sequence AI"
; jstr jls_cea2c35ee5baf9e1 " Selected AI: "

