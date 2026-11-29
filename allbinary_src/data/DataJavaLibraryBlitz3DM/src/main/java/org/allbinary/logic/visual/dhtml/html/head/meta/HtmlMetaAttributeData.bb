; jpackage org.allbinary.logic.visual.dhtml.html.head.meta
; jclass HtmlMetaAttributeData extends Object
; jfield HtmlMetaAttributeData id name
Global HtmlMetaAttributeData__sinit% = 0
Function HtmlMetaAttributeData__clinit%()
    If (HtmlMetaAttributeData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeData__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeData__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeData__init_2%(this%, p_id%, p_value%)
    Local l_id%, l_value%
    l_id = p_id
    l_value = p_value
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaAttributeData__initFields(this)
    HtmlMetaAttributeData__uset_name(this, l_value)
    HtmlMetaAttributeData__uset_id(this, l_id)
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeData__new_2%(p_id%, p_value%)
    Local this%
    HtmlMetaAttributeData__clinit()
    this = jnew(jcid_HtmlMetaAttributeData, jsize_HtmlMetaAttributeData)
    HtmlMetaAttributeData__init_2(this, p_id, p_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlMetaAttributeData__m_equals_1__pO%(this%, p_htmlMetaAttributeData%)
    Local l_htmlMetaAttributeData%
    l_htmlMetaAttributeData = p_htmlMetaAttributeData
    If (jgetf_id(l_htmlMetaAttributeData) = HtmlMetaAttributeData__uget_id(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlMetaAttributeData__m_toString_0%(this%)
    Return HtmlMetaAttributeData__uget_name(this)
    Return 0
    Return 0
End Function

