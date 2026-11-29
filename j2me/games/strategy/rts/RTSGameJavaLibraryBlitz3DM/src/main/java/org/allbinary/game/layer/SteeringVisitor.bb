; jpackage org.allbinary.game.layer
; jclass SteeringVisitor extends Visitor
; jfield SteeringVisitor list
Global SteeringVisitor__sinit% = 0
Function SteeringVisitor__clinit%()
    If (SteeringVisitor__sinit <> 0) Then
        Return 0
    EndIf
    SteeringVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function SteeringVisitor__initFields%(this%)
    SteeringVisitor__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SteeringVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SteeringVisitor__initFields(this)
    Return 0
End Function
Function SteeringVisitor__new_0%()
    Local this%
    SteeringVisitor__clinit()
    this = jnew(jcid_SteeringVisitor, jsize_SteeringVisitor)
    SteeringVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SteeringVisitor__m_getList_0%(this%)
    Return SteeringVisitor__uget_list(this)
    Return 0
    Return 0
End Function

