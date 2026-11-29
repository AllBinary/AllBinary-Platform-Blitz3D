; jpackage org.allbinary.game.ag.ai
; jclass LastKeyAIVisitorFactory extends Object
Global LastKeyAIVisitorFactory__sinit% = 0
Global LastKeyAIVisitorFactory__sv_instance% = 0
Function LastKeyAIVisitorFactory__sget_instance%()
    LastKeyAIVisitorFactory__clinit()
    Return LastKeyAIVisitorFactory__sv_instance
    Return 0
End Function
Function LastKeyAIVisitorFactory__sset_instance%(v%)
    LastKeyAIVisitorFactory__clinit()
    LastKeyAIVisitorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LastKeyAIVisitorFactory__clinit%()
    If (LastKeyAIVisitorFactory__sinit <> 0) Then
        Return 0
    EndIf
    LastKeyAIVisitorFactory__sinit = 1
    Object__clinit()
    LastKeyAIVisitorFactory__sv_instance = LastKeyAIVisitor__new_0()
    Return 0
    Return 0
End Function
Function LastKeyAIVisitorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LastKeyAIVisitorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LastKeyAIVisitorFactory__initFields(this)
    Return 0
End Function
Function LastKeyAIVisitorFactory__new_0%()
    Local this%
    LastKeyAIVisitorFactory__clinit()
    this = jnew(jcid_LastKeyAIVisitorFactory, jsize_LastKeyAIVisitorFactory)
    LastKeyAIVisitorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LastKeyAIVisitorFactory__s_getInstance_0%()
    LastKeyAIVisitorFactory__clinit()
    Return LastKeyAIVisitorFactory__sget_instance()
    Return 0
    Return 0
End Function

