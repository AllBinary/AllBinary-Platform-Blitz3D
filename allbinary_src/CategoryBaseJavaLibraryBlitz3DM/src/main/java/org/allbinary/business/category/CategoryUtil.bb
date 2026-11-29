; jpackage org.allbinary.business.category
; jclass CategoryUtil extends Object
Global CategoryUtil__sinit% = 0
Function CategoryUtil__clinit%()
    If (CategoryUtil__sinit <> 0) Then
        Return 0
    EndIf
    CategoryUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function CategoryUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryUtil__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryUtil__new_0%()
    Local this%
    CategoryUtil__clinit()
    this = jnew(jcid_CategoryUtil, jsize_CategoryUtil)
    CategoryUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryUtil__s_getPathLevel_1__pO%(p_categoryPath%)
    Local l_categoryPath%, l_count%
    CategoryUtil__clinit()
    l_categoryPath = p_categoryPath
    l_count = StringUtils__s_countMatches_2__hSS(jm_toString_0(l_categoryPath), jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_count
    Return 0
    Return 0
End Function
Function CategoryUtil__s_getNameFromNode_1__pO%(p_node%)
    Local l_node%, l_attributes%, l_attrNode%, l_labelNode%
    CategoryUtil__clinit()
    l_node = p_node
    l_attributes = jm_getAttributes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_attrNode = jm_getNamedItem_1__hS(l_attributes, jgetf_LABEL(CategoryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_attrNode <> 0) Then
        Return jm_getValue_0(l_attrNode)
    Else
        l_labelNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(jgetf_LABEL(CategoryData__s_getInstance_0()), jm_getChildNodes_0(l_node))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_labelNode <> 0) Then
            Return DomNodeHelper__s_getTextNodeValue_1__hO(l_labelNode)
        EndIf
    EndIf
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

