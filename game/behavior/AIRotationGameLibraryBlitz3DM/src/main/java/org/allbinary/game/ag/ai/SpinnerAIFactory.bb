; jpackage org.allbinary.game.ag.ai
; jclass SpinnerAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
Global SpinnerAIFactory__sinit% = 0
Function SpinnerAIFactory__clinit%()
    If (SpinnerAIFactory__sinit <> 0) Then
        Return 0
    EndIf
    SpinnerAIFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SpinnerAIFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpinnerAIFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpinnerAIFactory__initFields(this)
    Return 0
End Function
Function SpinnerAIFactory__new_0%()
    Local this%
    SpinnerAIFactory__clinit()
    this = jnew(jcid_SpinnerAIFactory, jsize_SpinnerAIFactory)
    SpinnerAIFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpinnerAIFactory__m_getInstance_3__pOOO%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, jt_0%, l_direction%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, Canvas__sget_LEFT())
    l_direction = jt_0
    Return SpinnerAI__new_3(l_direction, l_ownerLayerInterface, l_gameInput)
    Return 0
    Return 0
End Function

