; jpackage org.allbinary.game.ag.ai
; jclass KeyPressesAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global KeyPressesAIFactory__sinit% = 0
Function KeyPressesAIFactory__clinit%()
    If (KeyPressesAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    KeyPressesAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function KeyPressesAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyPressesAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return KeyPressesAIFactory__initFields(this)
    Return 0
End Function
Function KeyPressesAIFactory__new_0%()
    Local this%
    KeyPressesAIFactory__clinit()
    this = jnew(jcid_KeyPressesAIFactory, jsize_KeyPressesAIFactory)
    KeyPressesAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyPressesAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, l_isSingleKeyProcessing%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_isSingleKeyProcessing = jm_isSingleKeyProcessing_0(InputFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isSingleKeyProcessing <> 0) Then
        Return KeyPressesAI__new_3(l_hashtable, l_ownerLayerInterface, l_gameInput)
    Else
        Return MultiKeyPressesAI__new_3(l_hashtable, l_ownerLayerInterface, l_gameInput)
    EndIf
    Return 0
    Return 0
End Function

