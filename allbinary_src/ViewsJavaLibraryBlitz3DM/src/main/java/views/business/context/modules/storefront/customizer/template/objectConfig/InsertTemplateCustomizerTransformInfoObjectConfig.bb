; jpackage views.business.context.modules.storefront.customizer.template.objectConfig
; jclass InsertTemplateCustomizerTransformInfoObjectConfig extends NoTemplateTransformInfoObjectConfig
; jfield InsertTemplateCustomizerTransformInfoObjectConfig logUtil
Global InsertTemplateCustomizerTransformInfoObjectConfig__sinit% = 0
Function InsertTemplateCustomizerTransformInfoObjectConfig__clinit%()
    If (InsertTemplateCustomizerTransformInfoObjectConfig__sinit <> 0) Then
        Return 0
    EndIf
    InsertTemplateCustomizerTransformInfoObjectConfig__sinit = 1
    NoTemplateTransformInfoObjectConfig__clinit()
    Return 0
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__initFields%(this%)
    InsertTemplateCustomizerTransformInfoObjectConfig__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    NoTemplateTransformInfoObjectConfig__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InsertTemplateCustomizerTransformInfoObjectConfig__initFields(this)
    Return 0
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__new_1%(p_transformInfoInterface%)
    Local this%
    InsertTemplateCustomizerTransformInfoObjectConfig__clinit()
    this = jnew(jcid_InsertTemplateCustomizerTransformInfoObjectConfig, jsize_InsertTemplateCustomizerTransformInfoObjectConfig)
    InsertTemplateCustomizerTransformInfoObjectConfig__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__init_2%(this%, p_transformInfoInterface%, p_document%)
    Local l_transformInfoInterface%, l_document%
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    NoTemplateTransformInfoObjectConfig__init_2(this, l_transformInfoInterface, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InsertTemplateCustomizerTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hU(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__new_2%(p_transformInfoInterface%, p_document%)
    Local this%
    InsertTemplateCustomizerTransformInfoObjectConfig__clinit()
    this = jnew(jcid_InsertTemplateCustomizerTransformInfoObjectConfig, jsize_InsertTemplateCustomizerTransformInfoObjectConfig)
    InsertTemplateCustomizerTransformInfoObjectConfig__init_2(this, p_transformInfoInterface, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__init_3%(this%, p_transformInfoInterface%, p_name%, p_type%)
    Local l_transformInfoInterface%, l_name%, l_type%
    l_transformInfoInterface = p_transformInfoInterface
    l_name = p_name
    l_type = p_type
    NoTemplateTransformInfoObjectConfig__init_3(this, l_transformInfoInterface, l_name, l_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InsertTemplateCustomizerTransformInfoObjectConfig__initFields(this)
    jm_setDocument_1__hU(this, jm_generate_1__hU(this, jm_toXmlDoc_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__new_3%(p_transformInfoInterface%, p_name%, p_type%)
    Local this%
    InsertTemplateCustomizerTransformInfoObjectConfig__clinit()
    this = jnew(jcid_InsertTemplateCustomizerTransformInfoObjectConfig, jsize_InsertTemplateCustomizerTransformInfoObjectConfig)
    InsertTemplateCustomizerTransformInfoObjectConfig__init_3(this, p_transformInfoInterface, p_name, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InsertTemplateCustomizerTransformInfoObjectConfig__m_set_1__pS%(this%, p_aParentViewName%)
    Local l_aParentViewName%, l_document%, l_parentComponentsNodeList%, jt_0%, l_componentNode%
    Local l_objectConfigNode%, l_parentComponentsNode%, l_transformInfoDomNodeView%
    l_aParentViewName = p_aParentViewName
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InsertTemplateCustomizerTransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_2406be0dea063267), l_aParentViewName), this, jr_str(jls_4d3be1c35a72b936))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_document = jm_toXmlDoc_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_parentComponentsNodeList = jm_getElementsByTagName_1__hS(l_document, jgetf_NAME(TransformInfosData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_parentComponentsNodeList <> 0)
    If jt_0 Then
        jt_0 = (jm_getLength_0(l_parentComponentsNodeList) > 0)
    EndIf
    If jt_0 Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InsertTemplateCustomizerTransformInfoObjectConfig__uget_logUtil(this), jr_str(jls_5a03e688d6834a93), this, jr_str(jls_4d3be1c35a72b936))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_componentNode = jm_item_1__hI(jm_getChildNodes_0(jm_item_1__hI(l_parentComponentsNodeList, 0)), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_componentNode <> 0) Then
            jm_removeChild_1__hO(l_document, l_componentNode)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_appendChild_1__hU(jm_item_1__hI(l_parentComponentsNodeList, 0), jm_toXmlNode_1__hO(TransformInfoDomNodeView__new_1(l_aParentViewName), l_document))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InsertTemplateCustomizerTransformInfoObjectConfig__uget_logUtil(this), jr_str(jls_51ac4bf63a0c6a9c), this, jr_str(jls_4d3be1c35a72b936))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_objectConfigNode = jm_item_1__hI(jm_getElementsByTagName_1__hS(l_document, jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0())), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_parentComponentsNode = jm_createElement_1__hS(l_document, jgetf_NAME(TransformInfosData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendChild_1__hO(l_objectConfigNode, l_parentComponentsNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_transformInfoDomNodeView = TransformInfoDomNodeView__new_1(l_aParentViewName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendChild_1__hU(l_parentComponentsNode, jm_toXmlNode_1__hO(l_transformInfoDomNodeView, l_document))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2406be0dea063267 "Setting: "
; jstr jls_4d3be1c35a72b936 "set()"
; jstr jls_51ac4bf63a0c6a9c "Setting"
; jstr jls_5a03e688d6834a93 "Replacing"

