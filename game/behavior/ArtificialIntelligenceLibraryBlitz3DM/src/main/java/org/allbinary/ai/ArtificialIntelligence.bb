; jpackage org.allbinary.ai
; jclass ArtificialIntelligence extends Object implements ArtificialIntelligenceInterface
Global ArtificialIntelligence__sinit% = 0
Global ArtificialIntelligence__sv_AI_ID% = 0
Function ArtificialIntelligence__sget_AI_ID%()
    ArtificialIntelligence__clinit()
    Return ArtificialIntelligence__sv_AI_ID
    Return 0
End Function
Function ArtificialIntelligence__sset_AI_ID%(v%)
    ArtificialIntelligence__clinit()
    ArtificialIntelligence__sv_AI_ID = v
    Return v
    Return 0
End Function
Global ArtificialIntelligence__sv_instance% = 0
Function ArtificialIntelligence__sget_instance%()
    ArtificialIntelligence__clinit()
    Return ArtificialIntelligence__sv_instance
    Return 0
End Function
Function ArtificialIntelligence__sset_instance%(v%)
    ArtificialIntelligence__clinit()
    ArtificialIntelligence__sv_instance = v
    Return v
    Return 0
End Function
Function ArtificialIntelligence__clinit%()
    If (ArtificialIntelligence__sinit <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligence__sinit = 1
    Object__clinit()
    ArtificialIntelligence__sv_AI_ID = 2
    ArtificialIntelligence__sv_instance = ArtificialIntelligence__new_0()
    Return 0
    Return 0
End Function
Function ArtificialIntelligence__initFields%(this%)
    Return 0
    Return 0
End Function
Function ArtificialIntelligence__s_getInstance_0%()
    ArtificialIntelligence__clinit()
    Return ArtificialIntelligence__sget_instance()
    Return 0
    Return 0
End Function
Function ArtificialIntelligence__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligence__initFields(this)
    Return 0
    Return 0
End Function
Function ArtificialIntelligence__new_0%()
    Local this%
    ArtificialIntelligence__clinit()
    this = jnew(jcid_ArtificialIntelligence, jsize_ArtificialIntelligence)
    ArtificialIntelligence__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ArtificialIntelligence__m_processAI_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    Return 0
    Return 0
End Function
Function ArtificialIntelligence__m_getId_0%(this%)
    Return 1
    Return 0
    Return 0
End Function

