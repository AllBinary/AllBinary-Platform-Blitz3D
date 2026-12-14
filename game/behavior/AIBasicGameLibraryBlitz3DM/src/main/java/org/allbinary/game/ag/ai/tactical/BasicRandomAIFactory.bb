; jpackage org.allbinary.game.ag.ai.tactical
; jclass BasicRandomAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global BasicRandomAIFactory__sinit% = 0
Function BasicRandomAIFactory__clinit%()
    If (BasicRandomAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicRandomAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicRandomAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicRandomAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicRandomAIFactory__initFields(this)
    Return 0
End Function
Function BasicRandomAIFactory__new_0%()
    Local this%
    BasicRandomAIFactory__clinit()
    this = jnew(jcid_BasicRandomAIFactory, jsize_BasicRandomAIFactory)
    BasicRandomAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicRandomAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, l_visitor%, l_inputProbability%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_visitor = jm_get_1__hO__xAny(l_hashtable, BasicAI__sget_AI_VISITOR())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_visitor = 0) Then
        jthrow(Exception__new_1(jr_str(jls_cc7d01830aa37496)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_inputProbability = jm_get_1__hO__xAny(l_hashtable, InputProbability__sget_INPUT_PROBABILITY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicRandomAI__new_4(l_ownerLayerInterface, l_gameInput, l_inputProbability, l_visitor)
    Return 0
    Return 0
End Function
; jstr jls_cc7d01830aa37496 "No Visitor Provided"

