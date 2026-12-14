; jpackage org.allbinary.game.ag.ai
; jclass ArrayAI extends BasicAI
; jfield ArrayAI artificialIntelligenceInterfaceArray
Global ArrayAI__sinit% = 0
Function ArrayAI__clinit%()
    If (ArrayAI__sinit <> 0) Then
        Return 0
    EndIf
    ArrayAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function ArrayAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function ArrayAI__init_3%(this%, p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local l_artificialIntelligenceInterface%, l_ownerLayerInterface%, l_gameInput%
    l_artificialIntelligenceInterface = p_artificialIntelligenceInterface
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ArrayAI__initFields(this)
    ArrayAI__uset_artificialIntelligenceInterfaceArray(this, l_artificialIntelligenceInterface)
    Return 0
    Return 0
End Function
Function ArrayAI__new_3%(p_artificialIntelligenceInterface%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    ArrayAI__clinit()
    this = jnew(jcid_ArrayAI, jsize_ArrayAI)
    ArrayAI__init_3(this, p_artificialIntelligenceInterface, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ArrayAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_size%, l_index%, jfirst_N70209%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_size = jr_alen(ArrayAI__uget_artificialIntelligenceInterfaceArray(this))
    l_index = 0
    jfirst_N70209 = 1
    Repeat
        If (Not jfirst_N70209) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70209 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_processAI_1__hO__xAllBinaryLayerManager(jr_aget(ArrayAI__uget_artificialIntelligenceInterfaceArray(this), l_index), l_allBinaryLayerManager)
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
Function ArrayAI__m_getArtificialIntelligenceInterface_0%(this%)
    Return ArrayAI__uget_artificialIntelligenceInterfaceArray(this)
    Return 0
    Return 0
End Function

