; jpackage org.allbinary.game.ag.ai
; jclass DiveAndDirectionalTrackingAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global DiveAndDirectionalTrackingAIFactory__sinit% = 0
Function DiveAndDirectionalTrackingAIFactory__clinit%()
    If (DiveAndDirectionalTrackingAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DiveAndDirectionalTrackingAIFactory__initFields(this)
    Return 0
End Function
Function DiveAndDirectionalTrackingAIFactory__new_0%()
    Local this%
    DiveAndDirectionalTrackingAIFactory__clinit()
    this = jnew(jcid_DiveAndDirectionalTrackingAIFactory, jsize_DiveAndDirectionalTrackingAIFactory)
    DiveAndDirectionalTrackingAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DiveAndDirectionalTrackingAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, l_visitorCanBeNull%, l_hashtable2%
    Local l_artificialIntelligenceInterface%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_visitorCanBeNull = jm_get_1__hO__xAny(l_hashtable, BasicAI__sget_AI_VISITOR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_visitorCanBeNull = 0) Then
        l_visitorCanBeNull = ThrustAIVisitorFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_hashtable2 = jm_getInstance_0(BasicProbabilityAIDataFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUU(l_hashtable2, BasicAI__sget_AI_VISITOR(), LastKeyAIVisitorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_artificialIntelligenceInterface = jm_getInstance_3__hOOO__xABHashtable_AllBinaryLayer_GameInput(BasicRandomAIFactory__new_0(), l_hashtable2, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DiveAndDirectionalTrackingAI__new_4(l_ownerLayerInterface, l_artificialIntelligenceInterface, l_gameInput, l_visitorCanBeNull)
    Return 0
    Return 0
End Function

