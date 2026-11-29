; jpackage org.allbinary.graphics.form.item.validation
; jclass TextItemVisitor extends Visitor
Global TextItemVisitor__sinit% = 0
Function TextItemVisitor__clinit%()
    If (TextItemVisitor__sinit <> 0) Then
        Return 0
    EndIf
    TextItemVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function TextItemVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function TextItemVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextItemVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function TextItemVisitor__new_0%()
    Local this%
    TextItemVisitor__clinit()
    this = jnew(jcid_TextItemVisitor, jsize_TextItemVisitor)
    TextItemVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextItemVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_value%
    l_anyType = p_anyType
    l_value = l_anyType
    If (jm_length_0(l_value) < 2) Then
        Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
    Else
        Return jgetf_FALSE(BooleanFactory__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function

