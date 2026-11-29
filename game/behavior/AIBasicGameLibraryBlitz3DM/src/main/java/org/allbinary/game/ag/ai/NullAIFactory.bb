; jpackage org.allbinary.game.ag.ai
; jclass NullAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global NullAIFactory__sinit% = 0
Global NullAIFactory__sv_NULL_AI% = 0
Function NullAIFactory__sget_NULL_AI%()
    NullAIFactory__clinit()
    Return NullAIFactory__sv_NULL_AI
    Return 0
End Function
Function NullAIFactory__sset_NULL_AI%(v%)
    NullAIFactory__clinit()
    NullAIFactory__sv_NULL_AI = v
    Return v
    Return 0
End Function
Function NullAIFactory__clinit%()
    If (NullAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullAIFactory__sinit = 1
    Object__clinit()
    NullAIFactory__sv_NULL_AI = NullAI__new_0()
    Return 0
    Return 0
End Function
Function NullAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullAIFactory__initFields(this)
    Return 0
End Function
Function NullAIFactory__new_0%()
    Local this%
    NullAIFactory__clinit()
    this = jnew(jcid_NullAIFactory, jsize_NullAIFactory)
    NullAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return NullAIFactory__sget_NULL_AI()
    Return 0
    Return 0
End Function
Function NullAIFactory__s_getInstance_0%()
    NullAIFactory__clinit()
    Return NullAIFactory__sget_NULL_AI()
    Return 0
    Return 0
End Function

