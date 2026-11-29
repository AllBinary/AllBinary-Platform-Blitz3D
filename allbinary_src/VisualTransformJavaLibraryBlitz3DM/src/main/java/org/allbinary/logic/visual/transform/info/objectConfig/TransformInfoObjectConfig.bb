; jpackage org.allbinary.logic.visual.transform.info.objectConfig
; jclass TransformInfoObjectConfig extends Object implements TransformInfoObjectConfigInterface
; jfield TransformInfoObjectConfig logUtil commonStrings ownerTransformInfoInterface document outputTypeName
Global TransformInfoObjectConfig__sinit% = 0
Function TransformInfoObjectConfig__clinit%()
    If (TransformInfoObjectConfig__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfig__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__initFields%(this%)
    TransformInfoObjectConfig__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfig__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_stringBuffer%
    l_transformInfoInterface = p_transformInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfig__initFields(this)
    TransformInfoObjectConfig__uset_ownerTransformInfoInterface(this, l_transformInfoInterface)
    jm_createDocument_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1862064e80d6a812))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (TransformInfoObjectConfig__uget_ownerTransformInfoInterface(this) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jm_getName_0(TransformInfoObjectConfig__uget_ownerTransformInfoInterface(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c2bd9307895d819d))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_e1ea34a584c1b79f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_36ba7f9c3f768e10))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__new_1%(p_transformInfoInterface%)
    Local this%
    TransformInfoObjectConfig__clinit()
    this = jnew(jcid_TransformInfoObjectConfig, jsize_TransformInfoObjectConfig)
    TransformInfoObjectConfig__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfig__init_2%(this%, p_transformInfoInterface%, p_document%)
    Local l_transformInfoInterface%, l_document%, l_node%, l_stringBuffer%
    l_transformInfoInterface = p_transformInfoInterface
    l_document = p_document
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfig__initFields(this)
    TransformInfoObjectConfig__uset_ownerTransformInfoInterface(this, l_transformInfoInterface)
    TransformInfoObjectConfig__uset_document(this, l_document)
    l_node = DomSearchHelper__s_getNodeNoThrow_2__hSU(jgetf_NAME(OutputTypeData__s_getInstance_0()), jm_getChildNodes_0(jm_getRootNode_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_node <> 0) Then
        jm_setOutputTypeName_1__hS(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_node))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1862064e80d6a812))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (TransformInfoObjectConfig__uget_ownerTransformInfoInterface(this) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jm_getName_0(TransformInfoObjectConfig__uget_ownerTransformInfoInterface(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c2bd9307895d819d))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_e1ea34a584c1b79f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_36d8425a9c4ef0f9))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__new_2%(p_transformInfoInterface%, p_document%)
    Local this%
    TransformInfoObjectConfig__clinit()
    this = jnew(jcid_TransformInfoObjectConfig, jsize_TransformInfoObjectConfig)
    TransformInfoObjectConfig__init_2(this, p_transformInfoInterface, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfig__init_3%(this%, p_transformInfoInterface%, p_name%, p_type%)
    Local l_transformInfoInterface%, l_name%, l_type%, l_configNameAttr%, l_objectConfigNode%
    Local l_stringBuffer%
    l_transformInfoInterface = p_transformInfoInterface
    l_name = p_name
    l_type = p_type
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectConfig__initFields(this)
    TransformInfoObjectConfig__uset_ownerTransformInfoInterface(this, l_transformInfoInterface)
    jm_createDocument_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_configNameAttr = jm_createAttribute_1__hS(TransformInfoObjectConfig__uget_document(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setValue_1__hS(l_configNameAttr, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectConfigNode = jm_item_1__hI(jm_getElementsByTagName_1__hS(TransformInfoObjectConfig__uget_document(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0())), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_objectConfigNode, l_configNameAttr)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1862064e80d6a812))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (TransformInfoObjectConfig__uget_ownerTransformInfoInterface(this) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jm_getName_0(TransformInfoObjectConfig__uget_ownerTransformInfoInterface(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c2bd9307895d819d))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_e1ea34a584c1b79f))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_34062eb7226d5e61))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__new_3%(p_transformInfoInterface%, p_name%, p_type%)
    Local this%
    TransformInfoObjectConfig__clinit()
    this = jnew(jcid_TransformInfoObjectConfig, jsize_TransformInfoObjectConfig)
    TransformInfoObjectConfig__init_3(this, p_transformInfoInterface, p_name, p_type)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectConfig__m_createDocument_0%(this%)
    Local l_objectConfigNode%
    TransformInfoObjectConfig__uset_document(this, DomDocumentHelper__s_create_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectConfigNode = jm_createElement_1__hS(TransformInfoObjectConfig__uget_document(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(TransformInfoObjectConfig__uget_document(this), l_objectConfigNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getTransformInfoInterface_0%(this%)
    Return TransformInfoObjectConfig__uget_ownerTransformInfoInterface(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_toXmlDoc_0%(this%)
    Return TransformInfoObjectConfig__uget_document(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_setDocument_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    TransformInfoObjectConfig__uset_document(this, l_document)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_containsView_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_objectConfigNode%, l_viewNodeList%, l_numberOfViews%
    Local l_index%, jfirst_N73165%, l_viewNode%, l_viewAttributes%, l_attrNode%
    l_transformInfoInterface = p_transformInfoInterface
    l_objectConfigNode = jm_item_1__hI(jm_getElementsByTagName_1__hS(TransformInfoObjectConfig__uget_document(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0())), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewNodeList = jm_getChildNodes_0(l_objectConfigNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberOfViews = jm_getLength_0(l_viewNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73165 = 1
    Repeat
        If (Not jfirst_N73165) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73165 = 0
        If (Not (l_index < l_numberOfViews)) Then
            Exit
        EndIf
        l_viewNode = jm_item_1__hI(l_viewNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_viewAttributes = jm_getAttributes_0(l_viewNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_attrNode = jm_getNamedItem_1__hS(l_viewAttributes, jgetf_NAME(TransformInfoData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hU(jm_getName_0(l_transformInfoInterface), jm_getValue_0(l_attrNode)) = 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getTemplateAttributes_0%(this%)
    Local l_componentNode%
    l_componentNode = jm_item_1__hI(jm_getElementsByTagName_1__hS(TransformInfoObjectConfig__uget_document(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0())), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getAttributes_0(l_componentNode)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getName_0%(this%)
    Local l_attrNode%
    l_attrNode = jm_getNamedItem_1__hS(jm_getTemplateAttributes_0(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getValue_0(l_attrNode)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_setName_1__pS%(this%, p_name%)
    Local l_name%, l_attrNode%
    l_name = p_name
    l_attrNode = jm_getNamedItem_1__hS(jm_getTemplateAttributes_0(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setValue_1__hS(l_attrNode, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getNodeVector_1__pS%(this%, p_nodeName%)
    Local l_nodeName%, l_componentsNodeList%, jt_0%, l_viewNodeVector%, l_numberOfViews%, l_stringBuffer%
    l_nodeName = p_nodeName
    l_componentsNodeList = jm_getElementsByTagName_1__hS(TransformInfoObjectConfig__uget_document(this), l_nodeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_componentsNodeList <> 0)
    If jt_0 Then
        jt_0 = (jm_getLength_0(l_componentsNodeList) > 0)
    EndIf
    If jt_0 Then
        l_viewNodeVector = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(TransformInfoData__s_getInstance_0()), jm_getChildNodes_0(jm_item_1__hI(l_componentsNodeList, 0)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_numberOfViews = jm_size_0(l_viewNodeVector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_32112a5d00ec4660))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, l_nodeName)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f38e6c753b2fe7fe))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hI(l_stringBuffer, l_numberOfViews)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_f0ae6fc9859101e1))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_viewNodeVector
    EndIf
    Return BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getTransformDomNodes_1__pS%(this%, p_nodeName%)
    Local l_nodeName%, l_viewVector%, l_viewNodeVector%, l_size%, l_index%, jfirst_N74757%, l_viewNode%
    l_nodeName = p_nodeName
    l_viewVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewNodeVector = jm_getNodeVector_1__hS(this, l_nodeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_viewNodeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74757 = 1
    Repeat
        If (Not jfirst_N74757) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74757 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_viewNode = jm_get_1__hI(l_viewNodeVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_viewVector, TransformInfoDomNode__new_1(l_viewNode))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_viewVector
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getTransforms_1__pS%(this%, p_nodeName%)
    Local l_nodeName%, l_viewVector%, l_viewNodeVector%, l_size%, l_index%, jfirst_N75154%, l_viewNode%
    l_nodeName = p_nodeName
    l_viewVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewNodeVector = jm_getNodeVector_1__hS(this, l_nodeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_viewNodeVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75154 = 1
    Repeat
        If (Not jfirst_N75154) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75154 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_viewNode = jm_get_1__hI(l_viewNodeVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_viewVector, jm_getTransformInfoInterface_0(TransformInfoDomNode__new_1(l_viewNode)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_viewVector
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getTransformsGroup_1__pS%(this%, p_group%)
    Local l_group%, l_viewVector%, l_GROUP_c1%, l_componentsNodeList%, jt_0%, l_componentsNode%
    Local l_length%, l_index%, jfirst_N76007%, l_node%, l_attributes%, l_attrNode%, l_value%
    Local l_viewNodeVector%, l_numberOfViews%, l_size%, jfirst_N76645%, l_viewNode%
    l_group = p_group
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_66deea4d4906c300), l_group), this, jr_str(jls_b90a8abaf74aa960))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_viewVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_GROUP_c1 = jgetf_GROUP(TransformInfosData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_componentsNodeList = jm_getElementsByTagName_1__hS(TransformInfoObjectConfig__uget_document(this), l_GROUP_c1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_componentsNodeList <> 0)
    If jt_0 Then
        jt_0 = (jm_getLength_0(l_componentsNodeList) > 0)
    EndIf
    If jt_0 Then
        l_componentsNode = jm_item_1__hI(l_componentsNodeList, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_length = jm_getLength_0(l_componentsNodeList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N76007 = 1
        Repeat
            If (Not jfirst_N76007) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76007 = 0
            If (Not (l_index < l_length)) Then
                Exit
            EndIf
            l_node = jm_item_1__hI(l_componentsNodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_attributes = jm_getAttributes_0(l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_attrNode = jm_getNamedItem_1__hS(l_attributes, l_GROUP_c1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_getValue_0(l_attrNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(l_value, l_group) = 0) Then
                l_componentsNode = l_node
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_viewNodeVector = DomSearchHelper__s_getAllNodes_2__hSU(jgetf_NAME(TransformInfoData__s_getInstance_0()), jm_getChildNodes_0(l_componentsNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_numberOfViews = jm_size_0(l_viewNodeVector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jr_concat(jr_str(jls_15fe90231b777121), jr_strOfLong(l_numberOfViews)), this, jr_str(jls_b90a8abaf74aa960))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_size = jm_size_0(l_viewNodeVector)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N76645 = 1
        Repeat
            If (Not jfirst_N76645) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76645 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_viewNode = jm_get_1__hI(l_viewNodeVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(l_viewVector, TransformInfoDomNode__new_1(l_viewNode))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            If (l_componentsNodeList = 0) Then
                jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jr_str(jls_0c30ba955071ec56), this, jr_str(jls_b90a8abaf74aa960))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jr_str(jls_27c0686007ec0712), this, jr_str(jls_b90a8abaf74aa960))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return l_viewVector
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getTransformDomNodes_0%(this%)
    Return jm_getTransformDomNodes_1__hS(this, jgetf_GROUP(TransformInfosData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getTransforms_0%(this%)
    Return jm_getTransforms_1__hS(this, jgetf_NAME(TransformInfosData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getGroupTransforms_0%(this%)
    Return jm_getTransforms_1__hS(this, jgetf_GROUP(TransformInfosData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getParentTransforms_0%(this%)
    Return jm_getTransforms_1__hS(this, jgetf_PARENT(TransformInfoData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getRootNode_0%(this%)
    Return jm_item_1__hI(jm_getElementsByTagName_1__hS(TransformInfoObjectConfig__uget_document(this), jgetf_NAME(TransformInfoObjectConfigData__s_getInstance_0())), 0)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_setOutputTypeName_1__pS%(this%, p_outputTypeName%)
    Local l_outputTypeName%
    l_outputTypeName = p_outputTypeName
    TransformInfoObjectConfig__uset_outputTypeName(this, l_outputTypeName)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getOutputTypeName_0%(this%)
    Return TransformInfoObjectConfig__uget_outputTypeName(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getInputOutputTypeName_0%(this%)
    Local l_node%
    l_node = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(InputOutputTypeData__s_getInstance_0()), jm_getChildNodes_0(jm_getRootNode_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DomNodeHelper__s_getTextNodeValue_1__hO(l_node)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getInputOutputTypeFile_0%(this%)
    Local l_node%
    l_node = DomSearchHelper__s_getNode_2__hUU(jgetf_FILE(InputOutputTypeData__s_getInstance_0()), jm_getChildNodes_0(jm_getRootNode_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DomNodeHelper__s_getTextNodeValue_1__hO(l_node)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_getImportUriPath_0%(this%)
    Local l_node%
    l_node = DomSearchHelper__s_getNode_2__hSU(jgetf_ROOT_IMPORT_URI(XslData__s_getInstance_0()), jm_getChildNodes_0(jm_getRootNode_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DomNodeHelper__s_getTextNodeValue_1__hO(l_node)
    Return 0
    Return 0
End Function
Function TransformInfoObjectConfig__m_toString_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (TransformInfoObjectConfig__uget_document(this) <> 0) Then
            Return XmlDocumentHelper__s_toString_1__hO(TransformInfoObjectConfig__uget_document(this))
        Else
            Return 0
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfoObjectConfig__uget_logUtil(this), jr_str(jls_e3e696f8112a9ab7), this, jgetf_TOSTRING(TransformInfoObjectConfig__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0c30ba955071ec56 "Number Of Nodes: NULL"
; jstr jls_15fe90231b777121 "Number Of Nodes: "
; jstr jls_1862064e80d6a812 "TransformInfo: "
; jstr jls_27c0686007ec0712 "Number Of Nodes: 0"
; jstr jls_32112a5d00ec4660 "Number Of "
; jstr jls_34062eb7226d5e61 "Constructor(TransformInfoInterface, name, type)"
; jstr jls_36ba7f9c3f768e10 "Constructor(TransformInfoInterface)"
; jstr jls_36d8425a9c4ef0f9 "Constructor(TransformInfoInterface, Document)"
; jstr jls_66deea4d4906c300 "Started: "
; jstr jls_b90a8abaf74aa960 "getTransformsGroup()"
; jstr jls_c2bd9307895d819d "No Owner!?#@"
; jstr jls_e1ea34a584c1b79f "~000AConstructed with document: "
; jstr jls_e3e696f8112a9ab7 "DOM Document error"
; jstr jls_f0ae6fc9859101e1 "getNodeVector(nodename)"
; jstr jls_f38e6c753b2fe7fe " Nodes: "

