; jpackage org.allbinary.game.ag.ai
; jclass UpDownVectorAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global UpDownVectorAIFactory__sinit% = 0
Function UpDownVectorAIFactory__clinit%()
    If (UpDownVectorAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    UpDownVectorAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UpDownVectorAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpDownVectorAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UpDownVectorAIFactory__initFields(this)
    Return 0
End Function
Function UpDownVectorAIFactory__new_0%()
    Local this%
    UpDownVectorAIFactory__clinit()
    this = jnew(jcid_UpDownVectorAIFactory, jsize_UpDownVectorAIFactory)
    UpDownVectorAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpDownVectorAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    Return UpDownVectorAI__new_2(l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

