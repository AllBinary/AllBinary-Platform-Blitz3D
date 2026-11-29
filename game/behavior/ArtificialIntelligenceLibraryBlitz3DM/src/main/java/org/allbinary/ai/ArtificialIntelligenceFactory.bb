; jpackage org.allbinary.ai
; jclass ArtificialIntelligenceFactory extends Object implements ArtificialIntelligenceFactoryInterface
Global ArtificialIntelligenceFactory__sinit% = 0
Function ArtificialIntelligenceFactory__clinit%()
    If (ArtificialIntelligenceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligenceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ArtificialIntelligenceFactory__initFields(this)
    Return 0
End Function
Function ArtificialIntelligenceFactory__new_0%()
    Local this%
    ArtificialIntelligenceFactory__clinit()
    this = jnew(jcid_ArtificialIntelligenceFactory, jsize_ArtificialIntelligenceFactory)
    ArtificialIntelligenceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ArtificialIntelligenceFactory__m_getInstance_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

