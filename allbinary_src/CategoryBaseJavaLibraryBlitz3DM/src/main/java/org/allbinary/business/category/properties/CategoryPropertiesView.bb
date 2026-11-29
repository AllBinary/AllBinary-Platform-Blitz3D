; jpackage org.allbinary.business.category.properties
; jclass CategoryPropertiesView extends Object implements DomNodeInterface
; jfield CategoryPropertiesView categoryPropertiesInterface
Global CategoryPropertiesView__sinit% = 0
Function CategoryPropertiesView__clinit%()
    If (CategoryPropertiesView__sinit <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CategoryPropertiesView__initFields%(this%)
    Return 0
    Return 0
End Function
Function CategoryPropertiesView__init_1%(this%, p_categoryPropertiesInterface%)
    Local l_categoryPropertiesInterface%
    l_categoryPropertiesInterface = p_categoryPropertiesInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesView__initFields(this)
    CategoryPropertiesView__uset_categoryPropertiesInterface(this, l_categoryPropertiesInterface)
    Return 0
    Return 0
End Function
Function CategoryPropertiesView__new_1%(p_categoryPropertiesInterface%)
    Local this%
    CategoryPropertiesView__clinit()
    this = jnew(jcid_CategoryPropertiesView, jsize_CategoryPropertiesView)
    CategoryPropertiesView__init_1(this, p_categoryPropertiesInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryPropertiesView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_categoryNode%, l_newCategoryNode%
    l_document = p_document
    l_categoryNode = jm_createElement_1__hS(l_document, jgetf_NAME(CategoryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newCategoryNode = l_categoryNode
    jm_setAttribute_2__hSS(l_newCategoryNode, jgetf_LABEL(CategoryData__s_getInstance_0()), jm_getValue_0(CategoryPropertiesView__uget_categoryPropertiesInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_categoryNode
    Return 0
    Return 0
End Function

