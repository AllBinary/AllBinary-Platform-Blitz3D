; jpackage org.allbinary.game.ag.ai
; jclass DiveAndDirectionalTrackingAICompositeVisitorFactory extends Object
Global DiveAndDirectionalTrackingAICompositeVisitorFactory__sinit% = 0
Function DiveAndDirectionalTrackingAICompositeVisitorFactory__clinit%()
    If (DiveAndDirectionalTrackingAICompositeVisitorFactory__sinit <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAICompositeVisitorFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAICompositeVisitorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAICompositeVisitorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DiveAndDirectionalTrackingAICompositeVisitorFactory__initFields(this)
    Return 0
End Function
Function DiveAndDirectionalTrackingAICompositeVisitorFactory__new_0%()
    Local this%
    DiveAndDirectionalTrackingAICompositeVisitorFactory__clinit()
    this = jnew(jcid_DiveAndDirectionalTrackingAICompositeVisitorFactory, jsize_DiveAndDirectionalTrackingAICompositeVisitorFactory)
    DiveAndDirectionalTrackingAICompositeVisitorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DiveAndDirectionalTrackingAICompositeVisitorFactory__m_getInstance_1__pO%(this%, p_diveBombAI%)
    Local l_diveBombAI%
    l_diveBombAI = p_diveBombAI
    Return Visitor__s_getInstance_0()
    Return 0
    Return 0
End Function

