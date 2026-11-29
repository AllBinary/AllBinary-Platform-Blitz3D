; jpackage org.allbinary.game.ag.ai
; jclass NullAI extends ArtificialIntelligence
Global NullAI__sinit% = 0
Function NullAI__clinit%()
    If (NullAI__sinit <> 0) Then
        Return 0
    EndIf
    NullAI__sinit = 1
    ArtificialIntelligence__clinit()
    Return 0
    Return 0
End Function
Function NullAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullAI__init_0%(this%)
    ArtificialIntelligence__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullAI__initFields(this)
    Return 0
    Return 0
End Function
Function NullAI__new_0%()
    Local this%
    NullAI__clinit()
    this = jnew(jcid_NullAI, jsize_NullAI)
    NullAI__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Return 0
    Return 0
End Function

