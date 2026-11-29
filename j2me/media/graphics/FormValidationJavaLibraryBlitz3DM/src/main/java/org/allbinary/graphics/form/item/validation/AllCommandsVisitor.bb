; jpackage org.allbinary.graphics.form.item.validation
; jclass AllCommandsVisitor extends Visitor
Global AllCommandsVisitor__sinit% = 0
Function AllCommandsVisitor__clinit%()
    If (AllCommandsVisitor__sinit <> 0) Then
        Return 0
    EndIf
    AllCommandsVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function AllCommandsVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllCommandsVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllCommandsVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function AllCommandsVisitor__new_0%()
    Local this%
    AllCommandsVisitor__clinit()
    this = jnew(jcid_AllCommandsVisitor, jsize_AllCommandsVisitor)
    AllCommandsVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllCommandsVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
    Return 0
    Return 0
End Function

