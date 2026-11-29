; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoDomNodeView extends TransformInfoDomNode implements DomNodeInterface
Global TransformInfoDomNodeView__sinit% = 0
Function TransformInfoDomNodeView__clinit%()
    If (TransformInfoDomNodeView__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNodeView__sinit = 1
    TransformInfoDomNode__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoDomNodeView__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoDomNodeView__init_2%(this%, p_transformInfoInterface%, p_mapping%)
    Local l_transformInfoInterface%, l_mapping%
    l_transformInfoInterface = p_transformInfoInterface
    l_mapping = p_mapping
    TransformInfoDomNode__init_2(this, l_transformInfoInterface, l_mapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNodeView__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoDomNodeView__new_2%(p_transformInfoInterface%, p_mapping%)
    Local this%
    TransformInfoDomNodeView__clinit()
    this = jnew(jcid_TransformInfoDomNodeView, jsize_TransformInfoDomNodeView)
    TransformInfoDomNodeView__init_2(this, p_transformInfoInterface, p_mapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNodeView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    TransformInfoDomNode__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNodeView__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoDomNodeView__new_1%(p_transformInfoInterface%)
    Local this%
    TransformInfoDomNodeView__clinit()
    this = jnew(jcid_TransformInfoDomNodeView, jsize_TransformInfoDomNodeView)
    TransformInfoDomNodeView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNodeView__init_b_2%(this%, p_name%, p_mappedName%)
    Local l_name%, l_mappedName%
    l_name = p_name
    l_mappedName = p_mappedName
    TransformInfoDomNode__init_2(this, l_name, l_mappedName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNodeView__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoDomNodeView__new_b_2%(p_name%, p_mappedName%)
    Local this%
    TransformInfoDomNodeView__clinit()
    this = jnew(jcid_TransformInfoDomNodeView, jsize_TransformInfoDomNodeView)
    TransformInfoDomNodeView__init_b_2(this, p_name, p_mappedName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNodeView__init_b_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    TransformInfoDomNode__init_2(this, l_name, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoDomNodeView__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoDomNodeView__new_b_1%(p_name%)
    Local this%
    TransformInfoDomNodeView__clinit()
    this = jnew(jcid_TransformInfoDomNodeView, jsize_TransformInfoDomNodeView)
    TransformInfoDomNodeView__init_b_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoDomNodeView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_transformInfoData%, l_subViewNode%, l_viewNameAttr%, l_componentNodeAttributes%
    Local l_mappedNameAttr%
    l_document = p_document
    l_transformInfoData = TransformInfoData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_subViewNode = jm_createElement_1__hS(l_document, jgetf_NAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewNameAttr = jm_createAttribute_1__hS(l_document, jgetf_NAME(l_transformInfoData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setValue_1__hS(l_viewNameAttr, jm_getName_0(jm_getTransformInfoInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_componentNodeAttributes = jm_getAttributes_0(l_subViewNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setNamedItem_1__hO(l_componentNodeAttributes, l_viewNameAttr)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getMappedName_0(this) <> 0) Then
        l_mappedNameAttr = jm_createAttribute_1__hS(l_document, jgetf_MAPPED(l_transformInfoData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setValue_1__hU(l_mappedNameAttr, jm_getMappedName_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setNamedItem_1__hO(l_componentNodeAttributes, l_mappedNameAttr)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_subViewNode
    Return 0
    Return 0
End Function

