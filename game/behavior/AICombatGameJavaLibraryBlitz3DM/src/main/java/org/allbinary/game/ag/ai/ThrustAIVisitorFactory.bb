; jpackage org.allbinary.game.ag.ai
; jclass ThrustAIVisitorFactory extends Object
Global ThrustAIVisitorFactory__sinit% = 0
Global ThrustAIVisitorFactory__sv_instance% = 0
Function ThrustAIVisitorFactory__sget_instance%()
    ThrustAIVisitorFactory__clinit()
    Return ThrustAIVisitorFactory__sv_instance
    Return 0
End Function
Function ThrustAIVisitorFactory__sset_instance%(v%)
    ThrustAIVisitorFactory__clinit()
    ThrustAIVisitorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ThrustAIVisitorFactory__clinit%()
    If (ThrustAIVisitorFactory__sinit <> 0) Then
        Return 0
    EndIf
    ThrustAIVisitorFactory__sinit = 1
    Object__clinit()
    ThrustAIVisitorFactory__sv_instance = ThrustAIVisitor__new_0()
    Return 0
    Return 0
End Function
Function ThrustAIVisitorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThrustAIVisitorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThrustAIVisitorFactory__initFields(this)
    Return 0
End Function
Function ThrustAIVisitorFactory__new_0%()
    Local this%
    ThrustAIVisitorFactory__clinit()
    this = jnew(jcid_ThrustAIVisitorFactory, jsize_ThrustAIVisitorFactory)
    ThrustAIVisitorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThrustAIVisitorFactory__s_getInstance_0%()
    ThrustAIVisitorFactory__clinit()
    Return ThrustAIVisitorFactory__sget_instance()
    Return 0
    Return 0
End Function

