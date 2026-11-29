; jpackage org.allbinary.business.category
; jclass CategoryComponent extends CategoryView implements TransformInterface
; jfield CategoryComponent NO_TYPE
Global CategoryComponent__sinit% = 0
Function CategoryComponent__clinit%()
    If (CategoryComponent__sinit <> 0) Then
        Return 0
    EndIf
    CategoryComponent__sinit = 1
    CategoryView__clinit()
    Return 0
    Return 0
End Function
Function CategoryComponent__initFields%(this%)
    CategoryComponent__uset_NO_TYPE(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryComponent__init_1%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    CategoryView__init_1(this, l_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryComponent__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryComponent__new_1%(p_categoryInterface%)
    Local this%
    CategoryComponent__clinit()
    this = jnew(jcid_CategoryComponent, jsize_CategoryComponent)
    CategoryComponent__init_1(this, p_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryComponent__m_getTypeId_0%(this%)
    Return CategoryComponent__uget_NO_TYPE(this)
    Return 0
    Return 0
End Function
Function CategoryComponent__m_getTransformDocumentInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CategoryComponent__m_getTransformInfoInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CategoryComponent__m_setTransformDocumentInterface_1__pO%(this%, p_viewDocumentInterface%)
    Local l_viewDocumentInterface%
    l_viewDocumentInterface = p_viewDocumentInterface
    Return 0
    Return 0
End Function
Function CategoryComponent__m_toXmlDoc_0%(this%)
    Local l_document%
    l_document = DomDocumentHelper__s_create_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_document, jm_toXmlNode_1__hO(CategoryView__new_1(jm_getCategoryInterface_0(this)), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_document
    Return 0
    Return 0
End Function
Function CategoryComponent__m_view_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

